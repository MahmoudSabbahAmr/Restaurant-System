package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Configration.CustomUserDetails;
import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Mapper.OrderMapper;
import com.spring.restaurentt.Model.DTO.OrderDto;
import com.spring.restaurentt.Model.entity.Order;
import com.spring.restaurentt.Model.entity.Product;
import com.spring.restaurentt.Model.entity.UserEntity;
import com.spring.restaurentt.Repo.OrderRepo;
import com.spring.restaurentt.Repo.ProductRepo;
import com.spring.restaurentt.Repo.UserRepo;
import com.spring.restaurentt.Service.OrderService;
import com.spring.restaurentt.controller.vm.OrderVm;
import com.spring.restaurentt.controller.vm.ProductOrderItemVm;
import com.spring.restaurentt.controller.vm.RequestOrderVm;
import com.spring.restaurentt.controller.vm.UserVm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    @Autowired
    OrderRepo orderRepo;
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private UserRepo userRepo;





    @Override
    public void createOrder(RequestOrderVm requestOrderVm) {// product ids / total prise/ total number
        if (Objects.isNull(requestOrderVm) ||
                Objects.isNull(requestOrderVm.getProductOrderItemVmList()) ||
                requestOrderVm.getProductOrderItemVmList().isEmpty()) {

            throw new SystemException("order.request.invalid", HttpStatus.BAD_REQUEST);
        }

        List<Integer> Ids = requestOrderVm.getProductOrderItemVmList().stream().map(vm -> vm.getProductId()).distinct().collect(Collectors.toList());

        List<Product> productsList = productRepo.findByProductIdIn(Ids);
        if (productsList.isEmpty()) {
            throw new SystemException("product.invalid", HttpStatus.NOT_FOUND);

        }
        if(productsList.stream().map(Product::getProductId).collect(Collectors.toList()).size() != Ids.size()){
            throw new SystemException("one.or.more.product.invalid", HttpStatus.BAD_REQUEST);
        }

        double totalPriceDb = 0;
        int totalNumberDb = 0;

        // احسب السعر الإجمالي
        for (ProductOrderItemVm item : requestOrderVm.getProductOrderItemVmList()) {
            for (Product product : productsList) {
                if (product.getProductId().equals(item.getProductId())) {
                    totalPriceDb += product.getPrice() * item.getQuantity();
                    totalNumberDb += item.getQuantity();
                }
            }
        }
        if (totalPriceDb!= requestOrderVm.getTotalPrice()){
            throw new SystemException("total.price.is.wrong", HttpStatus.BAD_REQUEST);
        }
        if (totalNumberDb!= requestOrderVm.getTotalNumber()){
            throw new SystemException("total.number.is.wrong", HttpStatus.BAD_REQUEST);
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails principal = (CustomUserDetails) authentication.getPrincipal(); // ✅ صح
        String username = principal.getUsername();

        Optional<UserEntity> user = userRepo.findByUsername(username);
        if (!user.isPresent()) {
            throw new SystemException("user.not.found", HttpStatus.BAD_REQUEST);
        }
        long userId = user.get().getId();

        Order order = new Order();
        String orderCode = "ORD-" + Year.now().getValue() + "-" + userId + "-" + UUID.randomUUID().toString();
        order.setCode(orderCode);
        order.setTotalPrice(totalPriceDb);
        order.setTotalNumber(totalNumberDb);
        order.setProducts(productsList);
        UserEntity user1 = user.get();
        order.setUser(user1);
        orderRepo.save(order);


    }




}