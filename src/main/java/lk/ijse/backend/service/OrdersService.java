package lk.ijse.backend.service;

import lk.ijse.backend.dto.OrdersDto;

import java.util.List;

public interface OrdersService {
    List<OrdersDto> getAllOrders();

    OrdersDto getOrderById(String id);

    OrdersDto placeOrder(OrdersDto dto);

    OrdersDto updateOrderStatus(String id, String status);

    void deleteOrder(String id);
}

