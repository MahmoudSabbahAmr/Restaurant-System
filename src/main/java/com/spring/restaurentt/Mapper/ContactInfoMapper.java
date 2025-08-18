package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.ChefDto;
import com.spring.restaurentt.Model.DTO.ContactInfoDto;
import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Model.entity.ContactInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ContactInfoMapper {
    ContactInfoMapper MAPPER = Mappers.getMapper(ContactInfoMapper.class);
    ContactInfoDto toContactInfoDto(ContactInfo contactInfo);
    List<ContactInfoDto> toContactInfoDtoList(List<ContactInfo> contactInfos);
    ContactInfo toContactInfo(ContactInfoDto contactInfoDto);
    List<ContactInfo> toContactInfoList(List<ContactInfoDto> contactInfoDtos);
}
