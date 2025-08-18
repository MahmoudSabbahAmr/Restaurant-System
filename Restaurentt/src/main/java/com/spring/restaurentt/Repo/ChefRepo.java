package com.spring.restaurentt.Repo;

import com.spring.restaurentt.Model.entity.Chef;
import org.springframework.boot.autoconfigure.jackson.JacksonProperties;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ChefRepo extends JpaRepository<Chef,Integer> {
}
