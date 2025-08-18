package com.spring.restaurentt.Model.DTO;

import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Model.entity.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "ChefDto" , description = " Data Transfer Object for ChefDto")
public class ChefDto {

    private Integer ChefId;
    private String ChefName;
    private String ChefSpec;
    private String ChefLogoPath;
    private String ChefFacebookLink;
    private String ChefTwitterLink;
    private String ChefInstagramLink;

    public static Chef toEntity(ChefDto dto) {
        return Chef.builder()
                .ChefId(dto.getChefId())
                .ChefName(dto.getChefName())
                .ChefSpec(dto.getChefSpec())
                .ChefLogoPath(dto.getChefLogoPath())
                .ChefFacebookLink(dto.getChefFacebookLink())
                .ChefInstagramLink(dto.getChefInstagramLink())
                .ChefTwitterLink(dto.getChefTwitterLink())
                .build();


    }

    public static ChefDto toDto(Chef chef) {
        return ChefDto.builder()
                .ChefId(chef.getChefId())
                .ChefName(chef.getChefName())
                .ChefSpec(chef.getChefSpec())
                .ChefLogoPath(chef.getChefLogoPath())
                .ChefFacebookLink(chef.getChefFacebookLink())
                .ChefInstagramLink(chef.getChefInstagramLink())
                .ChefTwitterLink(chef.getChefTwitterLink())
                .build();


    }
}


