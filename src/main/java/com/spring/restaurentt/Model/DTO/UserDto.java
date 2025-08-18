package com.spring.restaurentt.Model.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "UserDto" , description = " Data Transfer Object for UserDto")
public class UserDto {
    @Null(message = "invalid.id")
    private Integer id;
    @NotBlank(message = "username.notblank")
    private String username;
    @NotBlank(message = "password.notblank")
    private String password;
    @NotBlank(message = "name.notblank")
    private String name;
    private UserDetailsDto userDetailsDto;
}
