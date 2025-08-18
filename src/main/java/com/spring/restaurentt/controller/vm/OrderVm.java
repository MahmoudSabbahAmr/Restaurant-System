package com.spring.restaurentt.controller.vm;

import com.spring.restaurentt.Model.entity.UserEntity;
import com.spring.restaurentt.Validation.OnCreate;
import com.spring.restaurentt.Validation.OnUpdate;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.io.Serializable;
import java.util.List;

@Data
@Schema(name = "OrderVm" , description = " Data Transfer Object for OrderVm")
public class OrderVm implements Serializable {

    @Null(message = "error.id.MustBeNull", groups = OnCreate.class)
    @NotNull(message = "error.id.Null.Order", groups = OnUpdate.class)
    private Integer id;
    @NotBlank(message = "error.code.required")
    private String code;
    @PositiveOrZero(message = "error.totalPrice.positiveOrZero")
    private double totalPrice;
    @PositiveOrZero(message = "error.totalNumber.positiveOrZero")
    private double totalNumber;



}
