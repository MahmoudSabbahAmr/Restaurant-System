package com.spring.restaurentt.controller;

import com.spring.restaurentt.Model.DTO.OrderDto;
import com.spring.restaurentt.Model.entity.Order;
import com.spring.restaurentt.Service.OrderService;
import com.spring.restaurentt.Service.ProductService;
import com.spring.restaurentt.Service.UserService;
import com.spring.restaurentt.Validation.OnCreate;
import com.spring.restaurentt.Validation.OnUpdate;
import com.spring.restaurentt.controller.vm.OrderVm;
import com.spring.restaurentt.controller.vm.RequestOrderVm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@Validated
@Tag(name ="Order" , description = "APIs for managing orders")

public class OrderController {

    @Autowired
    private OrderService orderService;

        @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
        @PostMapping("/order/create-order")
        @Operation(
                summary = "Create a new order",
                description = "This endpoint allows the user to create a new order by providing product IDs, quantities, and total price."
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "201", description = "Order created successfully"),
                @ApiResponse(responseCode = "400", description = "Invalid order request or one or more products are invalid"),
                @ApiResponse(responseCode = "404", description = "Product not found")
        })
        public ResponseEntity< String> createOrder(@RequestBody @Valid RequestOrderVm requestOrderVm) {
            orderService.createOrder(requestOrderVm);
            return ResponseEntity.created(URI.create("/order/create-order")).body("Order created");


        }

    }



