package com.spring.restaurentt.controller;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:4200")

public class ProductController {

    @Autowired
    private ProductService productService;

    //GetAll
    @GetMapping("/getAll")
    public ResponseEntity<?> getAllCategory() {
        return productService.getAllCategory();
    }

    //save
    @PostMapping(path = "/saveProduct")
    public ResponseEntity<Void> save(@Valid @RequestBody ProductDto productDto) {
        productService.save(productDto);
        return ResponseEntity.created(URI.create("/saveProduct")).build();
    }

    @PostMapping(path = "/saveProductList")
    public List<ProductDto> saveAllProductById(@RequestBody List<ProductDto> products) {
        return productService.saveAllProduct(products);
    }

    //Update
    @PutMapping("/updateProduct")
    public ProductDto UpdateProductById(@RequestBody ProductDto productDto) {
        if (productDto.getProductId() == null) {
            throw new IllegalArgumentException("Product id is required");
        }
        return productService.save(productDto);
    }

    @PutMapping("/updateProductOfList")
    public List<ProductDto> UpdateListOfProductsById(@RequestBody List<ProductDto> products) {
        if (products == null) {
            throw new IllegalArgumentException("products is required");
        }
        return productService.UpdateListOfProductsById(products);

    }
    //Delete

    @DeleteMapping("/deleteProductById")
    public ResponseEntity<String> deleteByProductId(@RequestParam Integer productId) throws IdNotNullException {
        if (productId == null) {
            throw new IdNotNullException("product.delete");
        }
        productService.deleteByProductId(productId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/deleteListProductsByIds")
    public ResponseEntity<List<ProductDto>> deleteProductsByIds(@RequestBody List<Integer> ids) {
        productService.deleteAllByProductId(ids);
        return ResponseEntity.noContent().build();
    }

    //api to get all Product based on key for
//(name or desc)
    @GetMapping("/search")
    public ResponseEntity<List<ProductDto>> searchProducts(@RequestParam String key, @RequestParam int size, @RequestParam Long num) {
        List<ProductDto> result = productService.searchProducts(key, Pageable.ofSize(size));
        return ResponseEntity.ok(result);
    }


    @GetMapping("/searchByCategoryId/{categoryId}")
    public ResponseEntity<List<ProductDto>> getProductsByCategoryId(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(productService.getProductsByCategoryId(categoryId));
    }

}
