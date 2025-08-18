package com.spring.restaurentt.Model.DTO;


import com.spring.restaurentt.Model.entity.Product;
import static com.spring.restaurentt.Model.DTO.ProductDto.toEntity;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

    private Integer productId;
    @NotBlank
    private String productName;
    private String imagePath;
    private String description;
    private double price;




    public static Product toEntity(ProductDto dto) {
        return Product.builder()
                .productId(dto.getProductId())
                .productName(dto.getProductName())
                .imagePath(dto.getImagePath())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .build();
    }

    public static ProductDto toDto(Product product) {
        return ProductDto.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .imagePath(product.getImagePath())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }

}


