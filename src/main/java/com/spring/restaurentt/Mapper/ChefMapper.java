package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.ChefDto;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.controller.vm.ChefVm;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper(componentModel = "spring")
public interface ChefMapper {

    ChefDto toChefDto(Chef chef);
    Chef toChef(ChefDto dto);

    ChefVm fromDtoToVm(ChefDto dto);
    ChefDto fromVmToDto(ChefVm vm);

    List<ChefDto> toChefDtoList(List<Chef> chefs);
    List<Chef> toChefList(List<ChefDto> dtos);

    List<ChefVm> fromDtoListToVmList(List<ChefDto> dtos);
    List<ChefDto> fromVmListToDtoList(List<ChefVm> vms);
    ChefVm toChefVm(Chef chef);
}
