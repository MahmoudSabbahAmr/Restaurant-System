package com.spring.restaurentt.Service;

import com.spring.restaurentt.Exception.IdNotNullException;
import com.spring.restaurentt.Model.DTO.ContactInfoDto;
import com.spring.restaurentt.Model.DTO.ProductDto;

public interface ContactInfoService {



   public ContactInfoDto save(ContactInfoDto contactInfoDto) throws IdNotNullException;
}
