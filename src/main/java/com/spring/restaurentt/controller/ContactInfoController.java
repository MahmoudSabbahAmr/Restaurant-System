package com.spring.restaurentt.controller;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Model.DTO.ContactInfoDto;
import com.spring.restaurentt.Service.ContactInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name ="ContactInfo" , description = "APIs for managing ContactInfo")

public class ContactInfoController {

    @Autowired
    private ContactInfoService contactInfoService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "/contactInfo/save")
    @Operation(summary = "Save" , description = "Save One ContactInfo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "ContactInfo Saved success"),
    })
    public ContactInfoDto save(@RequestBody ContactInfoDto contactInfoDto) throws SystemException {
        return contactInfoService.save(contactInfoDto);
    }

}
