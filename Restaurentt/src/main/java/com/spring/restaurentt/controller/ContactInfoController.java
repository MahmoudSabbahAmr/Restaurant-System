package com.spring.restaurentt.controller;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.ContactInfoDto;
import com.spring.restaurentt.Service.ContactInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactInfoController {

    @Autowired
    private ContactInfoService contactInfoService;


    @PostMapping(path = "/save")
    public ContactInfoDto save(@RequestBody ContactInfoDto contactInfoDto) throws IdNotNullException {
        return contactInfoService.save(contactInfoDto);
    }

}
