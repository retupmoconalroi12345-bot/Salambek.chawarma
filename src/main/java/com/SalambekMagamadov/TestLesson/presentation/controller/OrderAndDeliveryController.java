package com.SalambekMagamadov.TestLesson.presentation.controller;

import com.SalambekMagamadov.TestLesson.domain.model.*;
import com.SalambekMagamadov.TestLesson.domain.repo.MenuItemRepo;
import com.SalambekMagamadov.TestLesson.presentation.service.*;
import com.SalambekMagamadov.TestLesson.presentation.service.dto.OrderDto;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;

@Slf4j
@Controller
public class OrderAndDeliveryController {

    private final MenuItemService menuItemService;
    private final OrderService orderService;
    private final DeliveryService deliveryService;
    private final UserService userService;
    private final SessionInfoService sessionInfoService;


    public OrderAndDeliveryController(MenuItemService menuItemService, OrderService orderService, DeliveryService deliveryService, UserService userService, SessionInfoService sessionInfoService) {
        this.menuItemService = menuItemService;
        this.orderService = orderService;
        this.deliveryService = deliveryService;
        this.userService = userService;
        this.sessionInfoService = sessionInfoService;
    }

    @GetMapping("/order")
    public String showOrderForm(Model model){
        model.addAttribute("orderDto", new OrderDto(
                sessionInfoService.getUsername(),
                sessionInfoService.getAddress(),
                sessionInfoService.getPhone()));
        model.addAttribute("sessionInfoService", sessionInfoService);
        return "order";
    }

    @PostMapping("/order/submit")
    public String orderSubmit(
            @Valid @ModelAttribute("orderDto") OrderDto orderDto,
            BindingResult result,
            Model model
    ) {

        if (result.hasErrors()){
            model.addAttribute("sessionInfoService", sessionInfoService);
            model.addAttribute("orderDto",orderDto);
            return "order";
        }

        sessionInfoService.setInfoFromOrderDto(orderDto);

//        log.info(String.valueOf(sessionInfoService));
//        log.info("userService.getUserByEmail:"+userService.getUserByEmail(sessionInfoService.getEmail()));
//        log.info("sessionInfoService.getEmail():"+sessionInfoService.getEmail());

        IUser user = userService.getUserByEmail(sessionInfoService.getEmail());
        user.setAddress(sessionInfoService.getAddress());
        user.setName(sessionInfoService.getUsername());
        user.setPhone(sessionInfoService.getPhone());

        Order order = new Order();
        order.setStatus(OrderStatus.NEW);
        order.setItemList(sessionInfoService.getCart());
        order.setTotalPrice(sessionInfoService.getTotalPrice());
        order.setDateTime(LocalDateTime.now());
        order.setUser(user);

        Delivery delivery = new Delivery();
        delivery.setDateTime(LocalDateTime.now());
        delivery.setPhone(sessionInfoService.getPhone());
        delivery.setAddress(sessionInfoService.getAddress());
        delivery.setOrder(order);

        orderService.createOrder((IOrder) delivery.getOrder());
        deliveryService.createDelivery((IDelivery) delivery);
        userService.createUser(user);
        return "redirect:/menu";
    }
}