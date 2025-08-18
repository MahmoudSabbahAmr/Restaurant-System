package com.spring.restaurentt.controller.vm;

import com.spring.restaurentt.Model.entity.Chef;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

import java.io.Serializable;

@Data
@Schema(name = "ChefVm" , description = " Data Transfer Object for ChefVm")
public class ChefVm implements Serializable {

    @NotNull(message = "error.idChef")
    private Integer ChefId;

    @NotBlank(message = "invalidChef.name")
    private String ChefName;

    @NotBlank(message = "invalid.spec")
    private String ChefSpec;

    @NotBlank(message = "invalid.logoPath")
    private String ChefLogoPath;

    @URL(message = "invalid.Facebook")
    private String ChefFacebookLink;

    @URL(message = "invalid.Twitter")
    private String ChefTwitterLink;

    @URL(message = "invalid.Insta")
    private String ChefInstagramLink;
}
