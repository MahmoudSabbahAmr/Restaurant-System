package com.spring.restaurentt.controller.vm;

import com.spring.restaurentt.Model.DTO.RoleDto;
import com.spring.restaurentt.Model.DTO.UserDetailsDto;
import com.spring.restaurentt.Model.entity.RoleEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Null;
import lombok.Data;

import java.util.List;

@Data
@Schema(name = "UserVm" , description = " Data Transfer Object for UserVm")
public class UserVm  {
    @Null(message = "invalid.id")
    private Integer id;
    @NotBlank(message = "username.notblank")
    private String username;
    @NotBlank(message = "password.notblank")
    private String password;
    @NotBlank(message = "name.notblank")
    private String name;
    private List<RoleDto> rolesDto;
    private UserDetailsDto userDetailsDto;

}
