package com.spring.restaurentt.controller;

import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Repo.ChefRepo;
import com.spring.restaurentt.Service.ChefService;
import com.spring.restaurentt.controller.vm.ChefVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Tag(name ="Chef" , description = "APIs for managing chefs")

public class ChefController {

    @Autowired
    private ChefService chefService;

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/chef/getAllChefs")
    @Operation(summary = "GetAll" , description = "Get All Chefs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Chefs retired success"),
    })
    public Page<ChefVm> getAllChefs(    @RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return chefService.getAllChef(pageable);
    }
}
