package com.spring.restaurentt.Repo;

import com.spring.restaurentt.Model.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface RoleRepo  extends JpaRepository<RoleEntity, Integer> {
        Optional<RoleEntity> findByCode(String code);
    }

