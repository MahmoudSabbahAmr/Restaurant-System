package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Mapper.OrderMapper;
import com.spring.restaurentt.Model.DTO.OrderDto;
import com.spring.restaurentt.Model.entity.Category;
import com.spring.restaurentt.Model.entity.Order;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.Repo.OrderRepo;
import com.spring.restaurentt.Repo.ProductRepo;
import com.spring.restaurentt.Service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    @Autowired
    OrderRepo orderRepo;
    @Autowired
    private ProductRepo productRepo;

    @Override
    public List<Order> findAllByOrderByIdAsc() {
        return orderRepo.findAllByOrderByIdAsc();
    }

  //List of ids (products)totalPricevtotalNumber
    @Transactional
    @Override
    public OrderDto createOrder(OrderDto orderDto) {
        List<Product> products = productRepo.findAllById(orderDto.getProductIds());

        double totalPrice = products.stream().mapToDouble(Product::getPrice).sum();
        int totalNumber = products.size();
        Order order = new Order();
        order.setProducts(products);
        order.setTotalPrice(totalPrice);
        order.setTotalNumber(totalNumber);
        Order savedOrder = orderRepo.save(order);
        return OrderDto.toDto(savedOrder);
    }
}