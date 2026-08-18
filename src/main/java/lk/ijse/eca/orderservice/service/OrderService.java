package lk.ijse.eca.orderservice.service;

import lk.ijse.eca.orderservice.dto.OrderRequestDTO;
import lk.ijse.eca.orderservice.dto.OrderResponseDTO;

import java.util.List;

public interface OrderService {
    OrderResponseDTO createOrder(OrderRequestDTO dto);
    OrderResponseDTO updateOrder(Long id, OrderRequestDTO dto);
    OrderResponseDTO getOrderById(Long id);
    List<OrderResponseDTO> getAllOrders();
    List<OrderResponseDTO> getOrdersByCustomer(String customerId);
    List<OrderResponseDTO> getOrdersByBook(String bookId);
    void deleteOrder(Long id);
}
