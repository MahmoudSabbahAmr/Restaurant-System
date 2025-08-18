package com.spring.restaurentt.controller;

import com.spring.restaurentt.Model.DTO.UserDto;
import com.spring.restaurentt.Model.requestandresponse.LoginRequest;
import com.spring.restaurentt.Model.requestandresponse.SignUpRequest;
import com.spring.restaurentt.Model.requestandresponse.TokenResponse;
import com.spring.restaurentt.Service.UserService;
import com.spring.restaurentt.controller.vm.UserVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name ="AuthController" , description = "APIs for managing AuthController")

public class AuthController {
      @Autowired
    private final UserService userService;

    //registerDeveloper
    @PostMapping("/registerDeveloper")
    @SecurityRequirements
    @Operation(summary = "RegisterDeveloper" , description = "Register User")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Register user success"),
    })
    public ResponseEntity<String> register(@RequestBody @Valid UserVm userVm) {
        userService.register(userVm);
        return ResponseEntity.ok("User registered successfully!");
    }

   //registerUser
    @PostMapping("/registerUser")
    @SecurityRequirements
    @Operation(summary = "RegisterUser" , description = "Register User Defult User")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Register user success"),
    })
    public ResponseEntity<String> registerUser(@RequestBody @Valid UserDto userDto) {
        userService.registerUser(userDto);
        return ResponseEntity.ok("User registered successfully!");
    }



    @PostMapping("/login")
    @SecurityRequirements
    @Operation(summary = "Login" , description = "Login User")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login user success"),
    })

    public ResponseEntity<TokenResponse> login(@RequestBody @Valid LoginRequest request) {
        TokenResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }

}
