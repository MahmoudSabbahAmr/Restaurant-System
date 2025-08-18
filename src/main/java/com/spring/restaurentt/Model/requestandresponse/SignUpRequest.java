package com.spring.restaurentt.Model.requestandresponse;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
        @NotBlank
        private String role;
        @NotBlank
        private String name;
}
