package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Mapper.CategoryMapper;
import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.Repo.CategoryRepo;
import com.spring.restaurentt.Service.CategoryService;
import com.spring.restaurentt.controller.vm.CategoryVm;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor

public class CategoryServiceImpl implements CategoryService {


    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private final CategoryMapper categoryMapper;


    //Get
    @Override
    @Cacheable(value = "allCategory", key =  "#pageable.pageNumber + ':' + #pageable.pageSize"
    )
    public Page<CategoryVm> getAllCategory(Pageable pageable) {
        Page<Category> categories = categoryRepo.findAll(pageable);
        if (categories.isEmpty()) {
            throw new SystemException("error.category.notFound", HttpStatus.NOT_FOUND);
        }
        return categories.map(category ->
                categoryMapper.fromDtoToVm(
                        categoryMapper.toCategoryDto(category)
                )
        );
    }

    // sorting Ascending
    @Override
    @Cacheable(value = "allCategory", key =  "#pageable.pageNumber + ':' + #pageable.pageSize"
    )
    public List<CategoryVm> getAllCategoriesSortedByName() {
        System.out.println("cash");

        return categoryRepo.findAllByOrderByCategoryNameAsc()
                .stream()
                .map(CategoryDto::toDto)
                .map(categoryMapper::fromDtoToVm)
                .collect(Collectors.toList());
    }


    //Save
    @Override
    @CacheEvict(value = "allCategory" ,allEntries = true)
    public CategoryVm save(CategoryVm vm)  {
        System.out.println("cash");
        if (vm.getCategoryId() != null) {
            throw new SystemException("error.id.null", HttpStatus.BAD_REQUEST);
        }
        CategoryDto dto = categoryMapper.fromVmToDto(vm);
        CategoryDto saved = CategoryDto.toDto(categoryRepo.save(CategoryDto.toEntity(dto)));
        return categoryMapper.fromDtoToVm(saved);
    }

    @Override
    @CacheEvict(value = "allCategory" ,allEntries = true)
    public List<CategoryVm> saveAllCategory(List<CategoryVm> categoryVms)  {
        for (CategoryVm vm : categoryVms) {
            if (vm.getCategoryId() != null) {
                throw new SystemException("error.id.null", HttpStatus.BAD_REQUEST);
            }
        }
        return categoryVms.stream()
                .map(this::save)
                .collect(Collectors.toList());
    }


    //Update
    @Override
    @CacheEvict(value = "allCategory" ,allEntries = true)
    public CategoryVm UpdateCategoryById(CategoryVm vm) {
        if (vm.getCategoryId() == null) {
            throw new SystemException("error.id.NotNull" , HttpStatus.BAD_REQUEST);
        }
        CategoryDto dto = categoryMapper.fromVmToDto(vm);
        Category updated = categoryRepo.save(CategoryDto.toEntity(dto));
        return categoryMapper.fromDtoToVm(CategoryDto.toDto(updated));
    }

    @Override
    @Transactional
    @CacheEvict(value = "allCategory" ,allEntries = true)
    public List<CategoryVm> UpdateAllCategory(List<CategoryVm> vms) {
        for (CategoryVm vm : vms) {
            if (vm.getCategoryId() == null) {
                throw new SystemException("error.id.NotNull" , HttpStatus.BAD_REQUEST);
            }
        }
        List<Category> updatedEntities = vms.stream()
                .map(categoryMapper::fromVmToDto)
                .map(CategoryDto::toEntity)
                .map(categoryRepo::save)
                .toList();
        return updatedEntities.stream()
                .map(CategoryDto::toDto)
                .map(categoryMapper::fromDtoToVm)
                .collect(Collectors.toList());
    }



    //Delete
    @Transactional
    @Override
    @CacheEvict(value = "allCategory" ,allEntries = true)
    public String deleteByCategoryId(Integer categoryId) {
        if (categoryId == null) {
            throw new SystemException("error.id.NotNull", HttpStatus.BAD_REQUEST);
        }

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new SystemException("error.category.notFound", HttpStatus.NOT_FOUND));

        for (Product product : category.getProducts()) {
            product.setCategory(null);
        }
        category.getProducts().clear();
        categoryRepo.delete(category);

        return "category.deleted.successfully";
    }


    @Transactional
    @Override
    @CacheEvict(value = "allCategory" ,allEntries = true)
    public String deleteAllByCategoryId(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new SystemException("error.id.NotNull", HttpStatus.BAD_REQUEST);
        }

        List<Category> categories = categoryRepo.findAllById(ids);

        if (categories.isEmpty()) {
            throw new SystemException("error.category.notFound", HttpStatus.NOT_FOUND);
        }

        categories.forEach(category -> {
            for (Product product : category.getProducts()) {
                product.setCategory(null);
            }
            category.getProducts().clear();
        });

        categoryRepo.deleteAll(categories);
        return "categories.deleted.successfully";
    }

}
