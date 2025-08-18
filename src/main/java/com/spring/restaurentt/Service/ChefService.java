package com.spring.restaurentt.Service;

import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.controller.vm.ChefVm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ChefService {


    public Page<ChefVm> getAllChef(Pageable pageable);
}
