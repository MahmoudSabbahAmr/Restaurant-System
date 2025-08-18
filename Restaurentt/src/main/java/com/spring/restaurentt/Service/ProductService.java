package com.spring.restaurentt.Service;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.ProductDto;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {

    //Get
    ResponseEntity<?> getAllCategory();
    //Save
    ProductDto save(ProductDto productDto);
    List<ProductDto> saveAllProduct(List<ProductDto> products);
    //Update
    ProductDto UpdateProductById(ProductDto productDto);
    List<ProductDto> UpdateListOfProductsById(List<ProductDto> productDtos);
    //Delete
    void deleteByProductId(Integer productId) throws IdNotNullException;
    void deleteAllByProductId(List<Integer> ids);

   // api to get all Product based on key for
     //       (name or desc)
    List<ProductDto> searchProducts(String key, Pageable pageable);

    List<ProductDto> getProductsByCategoryId(Integer categoryId);
}

