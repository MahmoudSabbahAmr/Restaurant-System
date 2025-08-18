package com.spring.restaurentt.controller;

import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Repo.ChefRepo;
import com.spring.restaurentt.Service.ChefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ChefController {

    @Autowired
    private ChefService chefService;


   @GetMapping(path = "/GetAllChef")
    public List<Chef> GetAllChef() {
       return chefService.GetAllChef();
    }

}
