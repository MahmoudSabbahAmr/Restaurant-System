package com.spring.restaurentt.Model.DTO;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "CategoryDto" , description = " Data Transfer Object for CategoryDto")
public class CategoryDto {


    private Integer categoryId;
    private String categoryName;
    private String logo;
    private Boolean flag;



    public static CategoryDto toDto(Category category) {
        return CategoryDto.builder()
                .categoryId(category.getCategoryId())
                .categoryName(category.getCategoryName())
                .logo(category.getLogo())
                .flag(category.isFlag())
                .build();
    }

    public static Category toEntity(CategoryDto dto) {
        return Category.builder()
                .categoryId(dto.getCategoryId())
                .categoryName(dto.getCategoryName())
                .logo(dto.getLogo())
                .flag(dto.getFlag())
                .build();
    }

}
