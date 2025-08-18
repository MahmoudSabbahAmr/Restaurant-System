package com.spring.restaurentt.Model.DTO;
import com.spring.restaurentt.Model.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class CategoryDto {

    @Null(message = "error.id.null")
    private Integer categoryId;
    @NotBlank(message = "invalid.name")
    private String categoryName;
    private String logo;
    private boolean flag;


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
                .flag(dto.isFlag())
                .build();
    }
}
