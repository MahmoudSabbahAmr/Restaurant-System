package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Repo.ChefRepo;
import com.spring.restaurentt.Service.ChefService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor


public class ChefServiceImpl implements ChefService {
    @Autowired
    private ChefRepo chefRepo;

    @Override
    public List<Chef> GetAllChef() {
        return chefRepo.findAll();
    }
}
