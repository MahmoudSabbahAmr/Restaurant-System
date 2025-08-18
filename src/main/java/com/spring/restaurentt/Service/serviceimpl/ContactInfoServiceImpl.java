package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Model.DTO.ContactInfoDto;
import com.spring.restaurentt.Model.entity.ContactInfo;
import com.spring.restaurentt.Repo.ContactInfoRepo;
import com.spring.restaurentt.Service.ContactInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {


  @Autowired
    private ContactInfoRepo contactInfoRepo;

    @Override
    public ContactInfoDto save(ContactInfoDto contactInfoDto) throws SystemException {
        if (contactInfoDto.getId() != null) {
            throw new SystemException("error.id.null" , HttpStatus.MULTI_STATUS);
        }

        ContactInfo entity = ContactInfoDto.toEntity(contactInfoDto);
        ContactInfo savedEntity = contactInfoRepo.save(entity);
        return ContactInfoDto.toDto(savedEntity);
    }

}
