package com.spring.restaurentt.Service;

import com.spring.restaurentt.Model.DTO.OrderDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Order;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;

public interface OrderService {
    List<Order> findAllByOrderByIdAsc();


    //List of ids (products)totalPricevtotalNumber
    OrderDto createOrder(OrderDto orderDto);


}
