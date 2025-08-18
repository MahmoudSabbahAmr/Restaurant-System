package com.spring.restaurentt.Model.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "RoleDto" , description = " Data Transfer Object for RoleDto")
public class RoleDto {
    private Integer role_id;
    private String code;

}
