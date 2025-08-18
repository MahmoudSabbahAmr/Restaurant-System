package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Configration.BundleConfig.BundleTranslatorService;
import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.Repo.ProductRepo;
import com.spring.restaurentt.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.spring.restaurentt.Model.DTO.ProductDto.toEntity;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private BundleTranslatorService bundleTranslatorService;


    //Get
    @Override
    public ResponseEntity<?> getAllCategory() {
        List<Product> products = productRepo.findAll();

        if (products == null || products.isEmpty()) {
            BundleMessage message = BundleTranslatorService.getBundleMessageInEnglishAndArabic("product.not.found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", message));
        }

        List<ProductDto> productDtos = products.stream()
                .map(ProductDto::toDto)
                .collect(Collectors.toList());

        BundleMessage message = BundleTranslatorService.getBundleMessageInEnglishAndArabic("product.found");

        Map<String, Object> response = new HashMap<>();
        response.put("message", message);
        response.put("data", productDtos);

        return ResponseEntity.ok(response);
    }


    //Save
    @Override
    public ProductDto save(ProductDto productDto) {
        Product product = toEntity(productDto);
        Product saved = productRepo.save(product);
        return ProductDto.toDto(saved);
    }

    @Override
    public List<ProductDto> saveAllProduct(List<ProductDto> productDtos) {
        List<Product> products = productDtos.stream()
                .map(ProductDto::toEntity)
                .collect(Collectors.toList());
        List<Product> saved = productRepo.saveAll(products);
        return saved.stream().map(ProductDto::toDto).collect(Collectors.toList());
    }

    //Update
    @Override
    public ProductDto UpdateProductById(ProductDto productDto) {
        if (productDto.getProductId() == null) {
            throw new IllegalArgumentException("Product id is required");
        }
        Product product = toEntity(productDto);
        Product updated = productRepo.save(product);
        return ProductDto.toDto(updated);
    }

    @Override
    public List<ProductDto> UpdateListOfProductsById(List<ProductDto> productDtos) {
        if (productDtos == null) {
            throw new IllegalArgumentException("products are required");
        }
        List<Product> products = productDtos.stream()
                .map(ProductDto::toEntity)
                .collect(Collectors.toList());
        List<Product> updated = productRepo.saveAll(products);
        return updated.stream().map(ProductDto::toDto).collect(Collectors.toList());
    }

    //Delete
    @Override
    public void deleteByProductId(Integer productId) throws IdNotNullException {
        if (productId == null) {
            throw new IdNotNullException("product.delete");
        }
        productRepo.deleteById(productId);
    }

    @Override
    public void deleteAllByProductId(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("ids are required");
        }
        productRepo.deleteAllById(ids);
    }

    //api to get all Product based on key for
//(name or desc)
    @Override
    public List<ProductDto> searchProducts(String key, Pageable pageable) {
        return productRepo.searchByNameOrDescription(key, pageable)
                .stream()
                .map(ProductDto::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getProductsByCategoryId(Integer categoryId) {
        return productRepo.findByCategory_CategoryId(categoryId).stream()
                .map(ProductDto::toDto)
                .collect(Collectors.toList());
    }
}




