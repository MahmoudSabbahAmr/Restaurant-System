package com.spring.restaurentt.Repo;

import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepo extends JpaRepository<Category,Integer> {

    void deleteByCategoryId(Integer categoryId);
    void deleteAllByCategoryId(Integer categoryId);
    // sorting Ascending
    List<Category> findAllByOrderByCategoryNameAsc();





}
