package com.spring.restaurentt.Repo;

import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Product;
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

    @Query("SELECT p FROM Product p WHERE LOWER(p.productName) LIKE LOWER(CONCAT('%', :key, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :key, '%'))")
    List<Product> searchByNameOrDescription(@Param("key") String key, Pageable pageable);



        List<Product> findByCategory_CategoryId(Integer categoryId);


}

