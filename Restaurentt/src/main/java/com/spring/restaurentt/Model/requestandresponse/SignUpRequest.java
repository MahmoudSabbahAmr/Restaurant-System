package com.spring.restaurentt.Model.requestandresponse;
import jakarta.validation.constraints.*;

public record SignUpRequest(
        @NotBlank
        @Size(min = 5, max = 60)
        String login,

        @NotBlank
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{7,}$",
                message = "error.password.invalid"
        )
        String password,

        @NotNull
        @Min(16)
        @Max(80)
        Integer age
) {}