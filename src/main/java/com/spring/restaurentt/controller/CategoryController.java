package com.spring.restaurentt.controller;

import com.spring.restaurentt.Configration.BundleConfig.BundleMessage;
import com.spring.restaurentt.Configration.BundleConfig.BundleTranslationService;

import com.spring.restaurentt.Service.CategoryService;
import com.spring.restaurentt.Validation.OnCreate;
import com.spring.restaurentt.Validation.OnUpdate;
import com.spring.restaurentt.controller.vm.CategoryVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@Validated
@Tag(name ="Category" , description = "APIs for managing categories")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    //GetAll
    @PreAuthorize("hasAuthority(T(com.spring.restaurentt.enums.RoleName).ADMIN.toString())")
    @GetMapping(path = "/category/getAllCategory")
    @Operation(summary = "GetAll" , description = "GetAllCategories")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categories retrieved success"),
            @ApiResponse(responseCode = "404", description = "Categories empty")
    })
    public Page<CategoryVm> getAllCategory(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return categoryService.getAllCategory(pageable);
    }

    //Save
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "/category/SaveCategory")
    @Operation(summary = "Save" , description = "Save One Category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Category saved successfully"),
    })
    public CategoryVm save(   @RequestBody @Valid  @Validated(OnCreate.class) CategoryVm categoryVm)  {
        return categoryService.save(categoryVm);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "/category/SaveCategorylist")
    @Operation(summary = "SaveList" , description = "Save List Of  Category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = " List Of Categories saved successfully"),
    })
    public List<CategoryVm> saveAllCategory(@RequestBody @Valid @Validated(OnCreate.class)List<@Valid CategoryVm> categoryVms)  {
        return categoryService.saveAllCategory(categoryVms);
    }

    //Update
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(path = "/category/updateCategory")
    @Operation(summary = "Update" , description = "Update Category By Id ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Update Category By Id Success"),
    })
    public CategoryVm UpdateCategoryById(@RequestBody @Valid @Validated(OnUpdate.class) CategoryVm categoryVm) {
        return categoryService.UpdateCategoryById(categoryVm);

    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(path = "/category/updateListOfCategory")
    @Operation(summary = "UpdateList" , description = "Update List Of Category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Update Lit Of Categories Success"),
    })
    public List<CategoryVm> UpdateListOfCategorysById(@RequestBody @Valid  @Validated(OnUpdate.class)  List<@Valid CategoryVm> categoryVms) {
        return categoryService.UpdateAllCategory(categoryVms);
    }

    //Delete
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = "/category/deleteCategoryById")
    @Operation(summary = "Delete" , description = "Delete Category By ID ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Delete Category By ID Success"),
    })
    public ResponseEntity<BundleMessage> deleteById(@RequestParam @Valid Integer categoryId) {
        String messageKey = categoryService.deleteByCategoryId(categoryId);
        return ResponseEntity.ok(BundleTranslationService.getBundleMessageInEnglishAndArabic(messageKey));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = "/category/deleteListCategoryByIds")
    @Operation(summary = "DeleteList" , description = "Delete List Of Category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Delete Categories Of List Success"),
    })
    public ResponseEntity<BundleMessage> deleteAllByCategoryId(@RequestBody @Valid List<Integer> ids) {
        String messageKey = categoryService.deleteAllByCategoryId(ids);
        return ResponseEntity.ok(BundleTranslationService.getBundleMessageInEnglishAndArabic(messageKey));
    }




    //for category order by name asc  sorting Ascending
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(path = "category/sorted")
    @Operation(summary = "GetAllSortedByLetters" , description = "Get Categories sorted")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Get Categories Sorted Success"),
    })

    public ResponseEntity<List<CategoryVm>> getCategoriesSorted() {
        return ResponseEntity.ok(categoryService.getAllCategoriesSortedByName());
    }

}