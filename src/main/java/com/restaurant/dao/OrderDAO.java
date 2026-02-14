package com.restaurant.dao;

import java.util.List;
import com.restaurant.model.Order;

public interface OrderDAO {

    void addOrder(Order order);
    List<Order> getAllOrders();
    Order getOrderById(int id);
    void updateOrder(Order order);
    void deleteOrder(int id);
}
