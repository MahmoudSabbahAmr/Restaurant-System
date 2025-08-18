package com.spring.restaurentt.Model.requestandresponse;

import jakarta.validation.constraints.NotBlank;


public record LoginRequest(
        @NotBlank String login,
        @NotBlank String password
) {}
