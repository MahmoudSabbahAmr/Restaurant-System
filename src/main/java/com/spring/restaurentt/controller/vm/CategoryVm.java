package com.spring.restaurentt.controller.vm;


import com.spring.restaurentt.Validation.OnCreate;
import com.spring.restaurentt.Validation.OnUpdate;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "CategoryVm" , description = " Data Transfer Object for CategoryVm")
public class CategoryVm implements Serializable {

    @Null(message = "error.id.null", groups = OnCreate.class)
    @NotNull(message = "error.id.NotNull", groups = OnUpdate.class)
    private Integer categoryId;

    @NotBlank(message = "invalid.name")
    private String categoryName;

    @NotBlank(message = "invalid.logo")
    private String logo;

    @NotNull(message = "invalid.flag")
    private Boolean flag;
}