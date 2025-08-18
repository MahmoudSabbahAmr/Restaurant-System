package com.spring.restaurentt.controller;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Service.ProductService;
import com.spring.restaurentt.Validation.OnCreate;
import com.spring.restaurentt.Validation.OnUpdate;
import com.spring.restaurentt.controller.vm.ProductVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/products")
@Validated
@Tag(name ="Product" , description = "APIs for managing products")

public class ProductController {

    @Autowired
    private ProductService productService;

    //Get
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(path = "/product/getAll")
    @Operation(summary = "GetAll" , description = "Get All Product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products retired Success"),
    })
    public Page<ProductVm> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return productService.getAllProducts(PageRequest.of(page, size));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(path = "/product/get-product-by-id")
    @Operation(summary = "GetProductByID" , description = "GetProductByID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product retired Success"),
    })
    public ResponseEntity<Page<ProductVm>> getProductById(@RequestParam Integer  id,
                                                          @RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "10") int size, Pageable pageable) {
        Pageable pageable1 = PageRequest.of(page, size);
        return ResponseEntity.ok(productService.getProductById(id , pageable1));

    }


   //save
   @PreAuthorize("hasRole('ADMIN')")
   @PostMapping(path = "/product/save")
   @Operation(summary = "Save" , description = "Save one product")
   @ApiResponses(value = {
           @ApiResponse(responseCode = "200", description = "Product Saved Success"),
   })
  public ResponseEntity<ProductVm> saveProduct(@RequestBody @Valid  @Validated(OnCreate.class) ProductVm productVm) {
    ProductVm saved = productService.save(productVm);
    return ResponseEntity.ok(saved);
}

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "/product/saveAllList")
    @Operation(summary = "SaveList" , description = "Save List Of Products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products Saved Success"),
    })
    public ResponseEntity<List<ProductVm>> saveAll(@RequestBody @Valid  @Validated(OnCreate.class) List<ProductVm> productVms) {
        return ResponseEntity.ok(productService.saveAllProduct(productVms));
    }


  //Update
  @PreAuthorize("hasRole('ADMIN')")
  @PutMapping(path = "/product/update")
  @Operation(summary = "Update" , description = "Update one product")
  @ApiResponses(value = {
          @ApiResponse(responseCode = "200", description = "Product Update Success"),
  })
  public ResponseEntity<ProductVm> updateProductById(@RequestBody @Valid  @Validated(OnUpdate.class) ProductVm productVm) {
      ProductVm updated = productService.UpdateProductById(productVm);
      return ResponseEntity.ok(updated);
  }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(path = "/product/updateList")
    @Operation(summary = "UpdateList" , description = " Update list Of products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products Updated Success"),
    })
    public ResponseEntity<List<ProductVm>> updateListOfProductsById(@RequestBody @Valid  @Validated(OnUpdate.class) List<ProductVm> productVms) {
        List<ProductVm> updatedList = productService.UpdateListOfProductsById(productVms);
        return ResponseEntity.ok(updatedList);
    }


    //Delete
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = "/product/deleteById")
    @Operation(summary = "Delete" , description = "Delete one product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product Delete Success"),
    })
    public ResponseEntity<String> deleteByProductId(@RequestParam Integer productId) {
        String result = productService.deleteByProductId(productId);
        return ResponseEntity.ok(result);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = "/product/deleteList")
    @Operation(summary = "DeleteList" , description = "Delete list Of  products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products Deleted Success"),
    })
    public ResponseEntity<String> deleteAllByProductId(@RequestBody List<Integer> ids) {
        String result = productService.deleteAllByProductId(ids);
        return ResponseEntity.ok(result);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(path = "/product/search")
    @Operation(summary = "Search" , description = "Search By Name")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product Search Success"),
    })
    public ResponseEntity<List<ProductVm>> searchProducts(
            @RequestParam String key,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        List<ProductVm> results = productService.searchProducts(key, pageable);
        return ResponseEntity.ok(results);
    }


    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(path = "/product/getByCategoryId")
    @Operation(summary = "GetByCategoryId" , description = "Get All Products By category Id ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products retired Success"),
    })
    public ResponseEntity<List<ProductVm>> getProductsByCategory(@RequestParam Integer categoryId) {
        List<ProductVm> products = productService.getProductsByCategoryId(categoryId);
        return ResponseEntity.ok(products);
    }


}