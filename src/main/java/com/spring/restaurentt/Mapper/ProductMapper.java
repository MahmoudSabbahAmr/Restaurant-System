package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.CategoryDto;
import com.spring.restaurentt.Model.DTO.ProductDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.controller.vm.ProductVm;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper(componentModel = "spring")
public interface ProductMapper {

    // DTO ⇄ Entity
    Product toProduct(ProductDto dto);
    ProductDto toProductDto(Product entity);
    List<Product> toProductList(List<ProductDto> dtos);
    List<ProductDto> toProductDtoList(List<Product> entities);

    // VM ⇄ DTO
    ProductDto fromVmToDto(ProductVm vm);
    ProductVm fromDtoToVm(ProductDto dto);
    List<ProductDto> fromVmListToDtoList(List<ProductVm> vms);
    List<ProductVm> fromDtoListToVmList(List<ProductDto> dtos);

    ProductVm toProductVm( Product product);

}
