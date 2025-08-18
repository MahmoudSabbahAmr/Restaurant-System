package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Mapper.ProductMapper;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.Repo.ProductRepo;
import com.spring.restaurentt.Service.ProductService;
import com.spring.restaurentt.controller.vm.ProductVm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


import java.util.List;

import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private ProductMapper productMapper;


  //GET
  @Override
  @Cacheable(value = "allProduct", key =  "#pageable.pageNumber + ':' + #pageable.pageSize"
  )
  public Page<ProductVm> getAllProducts(Pageable pageable) {
      System.out.println("cash");
      Page<Product> productPage = productRepo.findAll(pageable);
      if (productPage.isEmpty()) {
          throw new SystemException("error.product.notFound", HttpStatus.NOT_FOUND);
      }
      return productPage.map(product ->
              productMapper.fromDtoToVm(productMapper.toProductDto(product))
      );
  }
//تعديل اللي شيل اللي page
    @Override
    @Cacheable(value = "Product", key = " #id"
    )
    public Page<ProductVm> getProductById(Integer id, Pageable pageable) {
        if (Objects.isNull(id)) {
            throw new SystemException("id.is.null", HttpStatus.BAD_REQUEST);
        }
        Page<Product> page = productRepo.findByProductId(id, pageable);
        if (page.isEmpty()) {
            throw new SystemException("product.is.empty", HttpStatus.NOT_FOUND);
        }
        return page.map(product -> productMapper.toProductVm(product));

    }


    @Override
    @Cacheable(value = "allProduct", key="'list'")
    public List<ProductVm> getProductsByCategoryId(Integer categoryId) {

        if (categoryId == null) {
            throw new SystemException("error.id.NotNull", HttpStatus.BAD_REQUEST);
        }
        List<Product> products = productRepo.findByCategory_CategoryId(categoryId);
        if (products.isEmpty()) {
            throw new SystemException("error.products.notFound", HttpStatus.NOT_FOUND);
        }
        return products.stream()
                .map(ProductDto::toDto)
                .map(productMapper::fromDtoToVm)
                .collect(Collectors.toList());
    }


    @Override
    @Cacheable(value = "allProduct", key =  "#key + ':'  +  #pageable.pageNumber + ':' + #pageable.pageSize"
    )
    public List<ProductVm> searchProducts(String key, Pageable pageable) {
        System.out.println("cash");
        Page<Product> page = productRepo.findByProductNameContainingIgnoreCase(key, pageable);

        if (page.isEmpty()) {
            throw new SystemException("error.product.search.notFound", HttpStatus.NOT_FOUND);
        }

        return page.getContent().stream()
                .map(ProductDto::toDto)
                .map(productMapper::fromDtoToVm)
                .collect(Collectors.toList());
    }




    //Save
    @Override
    @CacheEvict(value = "allProduct" ,allEntries = true)
    @CachePut(value = "Product", key = "#result.id")

    public ProductVm save(ProductVm productVm) {
        if (productVm.getProductId() != null) {
            throw new SystemException("error.id.null.Product", HttpStatus.BAD_REQUEST);
        }
        ProductDto dto = productMapper.fromVmToDto(productVm);
        Product saved = productRepo.save(ProductDto.toEntity(dto));
        ProductDto savedDto = ProductDto.toDto(saved);
        return productMapper.fromDtoToVm(savedDto);
    }

    @Override
    @CacheEvict(value = "allProduct" ,allEntries = true)
    public List<ProductVm> saveAllProduct(List<ProductVm> productVms) {
        boolean hasId = productVms.stream()
                .anyMatch(p -> p.getProductId() != null);
        if (hasId) {
            throw new SystemException("error.id.null.Product", HttpStatus.BAD_REQUEST);
        }
        List<ProductDto> dtos = productMapper.fromVmListToDtoList(productVms);
        List<Product> entities = dtos.stream()
                .map(ProductDto::toEntity)
                .collect(Collectors.toList());
        List<Product> savedEntities = productRepo.saveAll(entities);
        List<ProductDto> savedDtos = savedEntities.stream()
                .map(ProductDto::toDto)
                .collect(Collectors.toList());
        return productMapper.fromDtoListToVmList(savedDtos);
    }
    //Update
    @Override
   @Caching(
           evict = {
                   @CacheEvict(value = "allProduct" ,allEntries = true) ,
                   @CacheEvict(value = "Product" ,key =  "#productVm.id")
           }
   )
    public ProductVm UpdateProductById(ProductVm productVm) {
        if (productVm.getProductId() == null) {
            throw new SystemException("error.id.NotNull.Product", HttpStatus.BAD_REQUEST);
        }
        ProductDto dto = productMapper.fromVmToDto(productVm);
        Product updated = productRepo.save(ProductDto.toEntity(dto));
        return productMapper.fromDtoToVm(ProductDto.toDto(updated));
    }

    @Override
    @Caching(
            evict = {
                    @CacheEvict(value = "allProduct" ,allEntries = true) ,
                    @CacheEvict(value = "Product" ,allEntries = true)
            }
    )
    public List<ProductVm> UpdateListOfProductsById(List<ProductVm> productVms) {
        for (ProductVm vm : productVms) {
            if (vm.getProductId() == null) {
                throw new SystemException("error.id.NotNull.Product", HttpStatus.BAD_REQUEST);
            }
        }
        List<Product> updatedEntities = productVms.stream()
                .map(productMapper::fromVmToDto)
                .map(ProductDto::toEntity)
                .map(productRepo::save)
                .toList();
        return updatedEntities.stream()
                .map(ProductDto::toDto)
                .map(productMapper::fromDtoToVm)
                .collect(Collectors.toList());
    }

    //Delete

    @Override
    @Caching(
            evict = {
                    @CacheEvict(value = "allProduct" ,allEntries = true) ,
                    @CacheEvict(value = "Product", key = "#productId")
            }
    )
    public String deleteByProductId(Integer productId) {
        if (productId == null) {
            throw new SystemException("error.id.NotNull.Product", HttpStatus.BAD_REQUEST);
        }
        if (!productRepo.existsById(productId)) {
            throw new SystemException("error.product.notFound", HttpStatus.NOT_FOUND);
        }
        productRepo.deleteById(productId);
        return "تم الحذف بنجاح ";
    }

    @Override
    @Caching(
            evict = {
                    @CacheEvict(value = "allProduct" ,allEntries = true) ,
                    @CacheEvict(value = "Product" ,allEntries = true)
            }
    )
    public String deleteAllByProductId(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new SystemException("error.ids.list.empty", HttpStatus.BAD_REQUEST);
        }
        List<Integer> notFoundIds = ids.stream()
                .filter(id -> !productRepo.existsById(id))
                .toList();
        if (!notFoundIds.isEmpty()) {
            throw new SystemException("error.product.notFound", HttpStatus.NOT_FOUND);
        }
        productRepo.deleteAllById(ids);
        return "تم حذف المنتجات بنجاح";
    }





}




