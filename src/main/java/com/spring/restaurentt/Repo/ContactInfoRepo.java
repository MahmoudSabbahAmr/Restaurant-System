package com.spring.restaurentt.Repo;

import com.spring.restaurentt.Model.entity.ContactInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactInfoRepo extends JpaRepository<ContactInfo,Integer> {
}
