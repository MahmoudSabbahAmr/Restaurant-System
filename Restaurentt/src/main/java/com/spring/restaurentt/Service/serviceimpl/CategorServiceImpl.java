package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Repo.CategoryRepo;
import com.spring.restaurentt.Service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class CategorServiceImpl implements CategoryService {

    //   @Autowired
//  private ModelMapper modelMapper;
    @Autowired
    private CategoryRepo categoryRepo;

    //Get
    @Override
    public List<CategoryDto> getAllCategory() {
        return categoryRepo.findAll()
                .stream()
                .map(CategoryDto::toDto)
                .collect(Collectors.toList());
    }


    //Save
    @Override
    public CategoryDto save(CategoryDto dto) throws IdNotNullException {
        if (Objects.nonNull(dto.getCategoryId())) {
            throw new IdNotNullException("error.id.null");
        }
        return CategoryDto.toDto(categoryRepo.save(CategoryDto.toEntity(dto)));
    }


    @Override
    public List<CategoryDto> saveAllCategory(List<CategoryDto> dtos) throws IdNotNullException {
        for (CategoryDto dto : dtos) {
            if (Objects.nonNull(dto.getCategoryId())) {
                throw new IdNotNullException("error.id.null");
            }
        }

        List<CategoryDto> result = new ArrayList<>();
        for (CategoryDto dto : dtos) {
            result.add(save(dto));
        }
        return result;
    }



    //Update
    @Override
    public CategoryDto UpdateCategoryById(CategoryDto dto) {
        if (dto.getCategoryId() == null) {
            throw new IllegalArgumentException("Category id is required");
        }
        Category updated = categoryRepo.save(CategoryDto.toEntity(dto));
        return CategoryDto.toDto(updated);
    }


    @Override
    public List<CategoryDto> UpdateAllCategory(List<CategoryDto> dtos) {
        if (dtos == null) {
            throw new IllegalArgumentException("categories are required");
        }
        List<Category> entities = dtos.stream()
                .map(CategoryDto::toEntity)
                .toList();
        List<Category> updated = categoryRepo.saveAll(entities);
        return updated.stream()
                .map(CategoryDto::toDto)
                .toList();
    }

   //Delete
    @Override
    public void deleteByCategoryId(Integer categoryId) {
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
        categoryRepo.deleteById(categoryId);
    }

    @Override
    public void deleteAllByCategoryId(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("ids are required");
        }
        categoryRepo.deleteAllById(ids);
    }

    @Override
    public List<Category> getAllCategoriesSortedByName() {
        return categoryRepo.findAllByOrderByCategoryNameAsc();
    }


}
