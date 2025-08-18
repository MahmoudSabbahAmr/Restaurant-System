package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Mapper.ChefMapper;
import com.spring.restaurentt.Model.DTO.ChefDto;
import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Repo.ChefRepo;
import com.spring.restaurentt.Service.ChefService;
import com.spring.restaurentt.controller.vm.ChefVm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChefServiceImpl implements ChefService {
    @Autowired
    private ChefRepo chefRepo;

    @Autowired
    private ChefMapper chefMapper;

    @Override
    @Cacheable(value = "allChef", key =  "#pageable.pageNumber + ':' + #pageable.pageSize"
    )
    public Page<ChefVm> getAllChef( Pageable pageable) {
        System.out.println("cash");
        Page<Chef> chefs = chefRepo.findAll(pageable);
        if (chefs.isEmpty()) {
            throw new SystemException("error.chefs.notFound", HttpStatus.NOT_FOUND);
        }
        return chefs.map(vm -> chefMapper.toChefVm(vm));
    }
}