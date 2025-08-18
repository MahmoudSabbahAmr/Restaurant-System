package com.spring.restaurentt.Model.DTO;

import com.spring.restaurentt.Model.entity.Order;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.Model.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "OrderDto" , description = " Data Transfer Object for OrderDto")
public class OrderDto {

    private Integer id;
    private String code;
    private double totalPrice;
    private double totalNumber;
    private List<Integer> productIds;



    public static Order toEntity(OrderDto dto) {
        return Order.builder()
                .id(dto.getId())
                .code(dto.getCode())
                .totalPrice(dto.getTotalPrice())
                .totalNumber(dto.getTotalNumber())
                .build();
    }

    public static OrderDto toDto(Order order) {
        List<Integer> productIds = null;
        if (order.getProducts() != null) {
            productIds = order.getProducts().stream()
                    .map(Product::getProductId)
                    .collect(Collectors.toList());
        }

        return OrderDto.builder()
                .id(order.getId())
                .code(order.getCode())
                .totalPrice(order.getTotalPrice())
                .totalNumber(order.getTotalNumber())
                .productIds(productIds)
                .build();
    }

}
