package com.spring.restaurentt.controller.vm;

import com.spring.restaurentt.Validation.OnCreate;
import com.spring.restaurentt.Validation.OnUpdate;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "ProductVm" , description = " Data Transfer Object for ProductVm")
public class ProductVm  implements Serializable {
    @Null(message = "error.id.null.Product", groups = OnCreate.class)
    @NotNull(message = "error.id.NotNull.Product", groups = OnUpdate.class)
    private Integer productId;
    @NotBlank(message = "invalid.product.name")
    private String productName;
    @NotBlank(message = "invalid.image.path")
    private String imagePath;
    @NotBlank(message = "invalid.description")
    private String description;
    @DecimalMin(value = "1.0", inclusive = true, message = "invalid.price")
    private Double price;}
