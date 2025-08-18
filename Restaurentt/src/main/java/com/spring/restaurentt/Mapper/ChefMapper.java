package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.ChefDto;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Model.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper
public interface ChefMapper {

    ChefMapper CHEF_MAPPER = Mappers.getMapper(ChefMapper.class);
    Chef toChef(ChefDto chefDto);
    ChefDto toChefDto(Chef chef);
    List<Chef> toChefList(List<ChefDto> chefs);
    List<ChefDto>toChefDtoList(List<Chef> chefs);

}
