package com.spring.restaurentt.Mapper;

import com.spring.restaurentt.Model.DTO.ChefDto;
import com.spring.restaurentt.Model.DTO.OrderDto;
import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Model.entity.Order;
import com.spring.restaurentt.controller.vm.OrderVm;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
    OrderDto toDto(Order order);
    Order toEntity(OrderDto dto);
    List<OrderDto> toDtoList(List<Order> orders);
    List<Order> toEntityList(List<OrderDto> dtos);

    OrderVm fromDtoToVm(OrderDto dto);
    OrderDto fromVmToDto(OrderVm vm);
    List<OrderVm> fromDtoListToVmList(List<OrderDto> dtos);
    List<OrderDto> fromVmListToDtoList(List<OrderVm> vms);
}