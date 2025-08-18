package com.spring.restaurentt.Repo;

import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    List<Product> findAllByProductId(Integer productId);
    void deleteByProductId(Integer categoryId);
    void deleteAllByProductId(Integer categoryId);

    Page<Product> findByProductNameContainingIgnoreCase(String productName, Pageable pageable);
    Page<Product> findByCategoryCategoryIdOrderByProductIdAsc(Pageable pageable ,    Integer id);
    List<Product> findByCategory_CategoryId(Integer categoryId);

    Page<Product> findByProductId(Integer productId, Pageable pageable);

     List<Product>findByProductIdIn(Collection<Integer> ids);


}

