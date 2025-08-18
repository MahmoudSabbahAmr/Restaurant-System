package com.spring.restaurentt.Model.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "UserDetailsDto" , description = " Data Transfer Object for UserDetailsDto")
public class UserDetailsDto {
    @Null(message = "invalid.id")
    private Integer id;
    private Integer age;
    private String phoneNumber;
    private String address;

}
