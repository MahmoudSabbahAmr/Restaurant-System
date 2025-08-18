package com.spring.restaurentt.controller;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.CategoryDto;

import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    //GetAll
    @GetMapping(path = "/getAllCategory")
    public List<CategoryDto> getAllCategory() {

        return categoryService.getAllCategory();
    }
    //Save
    @PostMapping(path = "/SaveCategory")
    public CategoryDto save(@Valid  @RequestBody CategoryDto dto) throws IdNotNullException {
        return categoryService.save(dto);
    }

    @PostMapping("/SaveCategorylist")
    public List<CategoryDto> saveAllCategory( @RequestBody List<CategoryDto> categories) throws IdNotNullException {
        return categoryService.saveAllCategory(categories);
    }

    //Update
    @PutMapping("/updateCategory")
    public CategoryDto UpdateCategoryById(@RequestBody CategoryDto categoryDto) {
        return categoryService.UpdateCategoryById(categoryDto);

    }

    @PutMapping("/updateListOfCategory")
    public List<CategoryDto> UpdateListOfCategorysById(@RequestBody   List<CategoryDto> categories) {
        return categoryService.UpdateAllCategory(categories);
    }
    //Delete
    @DeleteMapping(path = "/deleteCategoryById")
    public ResponseEntity<String> deleteById(@RequestParam Integer categoryId) {
        if (categoryId == null) {
            throw new IllegalArgumentException("categoryId is required");
        }
        categoryService.deleteByCategoryId(categoryId);
        return ResponseEntity.ok("Category deleted successfully");
    }

    @DeleteMapping(path = "/deleteListCategoryById")
    public ResponseEntity<String> deleteAllByCategoryId(@RequestBody List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("ids is required");
        }
        categoryService.deleteAllByCategoryId(ids);
        return ResponseEntity.ok("Categories deleted successfully");
    }


    //for category order by name asc
    @GetMapping("/sorted")
    public ResponseEntity<List<Category>> getCategoriesSorted() {
        return ResponseEntity.ok(categoryService.getAllCategoriesSortedByName());
    }

}