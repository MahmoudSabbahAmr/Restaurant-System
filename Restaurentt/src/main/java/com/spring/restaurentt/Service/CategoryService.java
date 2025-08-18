package com.spring.restaurentt.Service;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;

import java.util.List;

public interface CategoryService {
    //Get
    public List<CategoryDto> getAllCategory();

    //save
    CategoryDto save(CategoryDto categoryDto) throws IdNotNullException ;
    List<CategoryDto> saveAllCategory(List<CategoryDto> categoryDtos) throws IdNotNullException ;

    //update
    CategoryDto UpdateCategoryById(CategoryDto categoryDto);
    List<CategoryDto> UpdateAllCategory(List<CategoryDto> categoryDtos);

   //Delete
    void deleteByCategoryId(Integer categoryId);
    void deleteAllByCategoryId(List<Integer> ids);


    List<Category> getAllCategoriesSortedByName();

}
