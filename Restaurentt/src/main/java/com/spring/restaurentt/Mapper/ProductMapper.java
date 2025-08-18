package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper
public interface ProductMapper {

    ProductMapper PRODUCT_MAPPER = Mappers.getMapper(ProductMapper.class);
    Product toProduct(ProductDto productDto);
    ProductDto  toProductDto(Product product);
    List<Product> toProductList(List<ProductDto> products);
    List<ProductDto>toProductDtoList(List<Product> products);

}
