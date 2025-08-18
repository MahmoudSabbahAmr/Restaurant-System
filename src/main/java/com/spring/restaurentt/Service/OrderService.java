package com.spring.restaurentt.Service;

import com.spring.restaurentt.Model.DTO.OrderDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Order;
import com.spring.restaurentt.controller.vm.OrderVm;
import com.spring.restaurentt.controller.vm.RequestOrderVm;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;

public interface OrderService {

    void createOrder( RequestOrderVm requestOrderVm);




}
