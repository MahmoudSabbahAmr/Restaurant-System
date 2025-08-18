package com.spring.restaurentt.Service;

import com.spring.restaurentt.controller.vm.ProductVm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    //Get
    Page<ProductVm> getAllProducts(Pageable pageable);

    Page<ProductVm> getProductById( Integer id  ,  Pageable pageable );


    //Save
    ProductVm save(ProductVm productVm);
    List<ProductVm> saveAllProduct(List<ProductVm> productVms);

    ProductVm UpdateProductById(ProductVm productVm);

    List<ProductVm> UpdateListOfProductsById(List<ProductVm> productVms);



    String deleteByProductId(Integer productId);
    String deleteAllByProductId(List<Integer> ids);

   // api to get all Product based on key for

     //       (name or desc)
     List<ProductVm> searchProducts(String key, Pageable pageable);

    List<ProductVm> getProductsByCategoryId(Integer categoryId);
}

