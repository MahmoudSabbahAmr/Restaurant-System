package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.controller.vm.CategoryVm;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
  // DTO to Entity
  Category toCategory(CategoryDto categoryDto);
  CategoryDto toCategoryDto(Category category);
  List<Category> toCategoryList(List<CategoryDto> categories);
  List<CategoryDto> toCategoryDtoList(List<Category> categories);

  // VM to DTO
  CategoryDto fromVmToDto(CategoryVm vm);
  CategoryVm fromDtoToVm(CategoryDto dto);
  List<CategoryDto> fromVmListToDtoList(List<CategoryVm> vms);
  List<CategoryVm> fromDtoListToVmList(List<CategoryDto> dtos);

}
