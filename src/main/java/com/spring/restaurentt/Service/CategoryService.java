package com.spring.restaurentt.Service;

import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.controller.vm.CategoryVm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    //Get
    Page<CategoryVm> getAllCategory(Pageable pageable);

    //save
    CategoryVm save(CategoryVm categoryVm)  ;
    List<CategoryVm> saveAllCategory(List<CategoryVm> CategoryVms) ;

    //update
    CategoryVm UpdateCategoryById(CategoryVm categoryVm);
    List<CategoryVm> UpdateAllCategory(List<CategoryVm> categoryVms);

   //Delete
    String deleteByCategoryId(Integer categoryId);
    String  deleteAllByCategoryId(List<Integer> ids);

    // sorting Ascending
    List<CategoryVm> getAllCategoriesSortedByName();

}
