package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CategoryMapper {
  CategoryMapper CATEGORY_MAPPER = Mappers.getMapper(CategoryMapper.class);
  Category toCategory(CategoryDto categoryDto);
  CategoryDto  toCategoryDto(Category category);
  List<Category>toCategoryList(List<CategoryDto> categories);
  List<CategoryDto>toCategoryDtoList(List<Category> categories);

}
