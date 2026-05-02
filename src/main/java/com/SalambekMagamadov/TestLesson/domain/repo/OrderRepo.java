package com.SalambekMagamadov.TestLesson.domain.repo;

import com.SalambekMagamadov.TestLesson.domain.model.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public interface OrderRepo {
    IOrder saveOrder(IOrder order);
    IOrder updateOrder(IOrder order);
    IOrder updateOrderStatus(Long orderId, OrderStatus status);
    //    Order getOrderById(Long id);
    List<IOrder> getOrdersByUser(IUser user);
    List<IOrder> getOrdersByStatus(OrderStatus orderStatus);
}