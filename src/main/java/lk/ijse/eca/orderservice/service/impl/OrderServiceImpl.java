package lk.ijse.eca.orderservice.service.impl;

import lk.ijse.eca.orderservice.client.BookServiceClient;
import lk.ijse.eca.orderservice.client.CustomerServiceClient;
import lk.ijse.eca.orderservice.dto.BookDto;
import lk.ijse.eca.orderservice.dto.CustomerDto;
import lk.ijse.eca.orderservice.dto.OrderRequestDTO;
import lk.ijse.eca.orderservice.dto.OrderResponseDTO;
import lk.ijse.eca.orderservice.entity.Order;
import lk.ijse.eca.orderservice.repository.OrderRepository;
import lk.ijse.eca.orderservice.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    private final OrderRepository orderRepository;
    private final CustomerServiceClient customerServiceClient;
    private final BookServiceClient bookServiceClient;

    public OrderServiceImpl(OrderRepository orderRepository,
                            CustomerServiceClient customerServiceClient,
                            BookServiceClient bookServiceClient) {
        this.orderRepository = orderRepository;
        this.customerServiceClient = customerServiceClient;
        this.bookServiceClient = bookServiceClient;
    }

    @Override
    public OrderResponseDTO createOrder(OrderRequestDTO dto) {
        log.info("Validating Customer ID {} and Book ID {}", dto.getCustomerId(), dto.getBookId());

        CustomerDto customer = customerServiceClient.getCustomer(dto.getCustomerId());
        BookDto book = bookServiceClient.getBook(dto.getBookId());

        double unitPrice = book.getPrice() != null ? book.getPrice() : 0.0;
        double totalPrice = unitPrice * dto.getQuantity();

        Order order = new Order();
        order.setOrderDate(dto.getOrderDate());
        order.setCustomerId(dto.getCustomerId());
        order.setBookId(dto.getBookId());
        order.setQuantity(dto.getQuantity());
        order.setTotalPrice(totalPrice);

        Order saved = orderRepository.save(order);
        return mapToResponse(saved, customer, book);
    }

    @Override
    public OrderResponseDTO updateOrder(Long id, OrderRequestDTO dto) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));

        CustomerDto customer = customerServiceClient.getCustomer(dto.getCustomerId());
        BookDto book = bookServiceClient.getBook(dto.getBookId());

        double unitPrice = book.getPrice() != null ? book.getPrice() : 0.0;
        double totalPrice = unitPrice * dto.getQuantity();

        existing.setOrderDate(dto.getOrderDate());
        existing.setCustomerId(dto.getCustomerId());
        existing.setBookId(dto.getBookId());
        existing.setQuantity(dto.getQuantity());
        existing.setTotalPrice(totalPrice);

        Order updated = orderRepository.save(existing);
        return mapToResponse(updated, customer, book);
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
        CustomerDto customer = fetchCustomerQuietly(order.getCustomerId());
        BookDto book = fetchBookQuietly(order.getBookId());
        return mapToResponse(order, customer, book);
    }

    @Override
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(order -> {
                    CustomerDto c = fetchCustomerQuietly(order.getCustomerId());
                    BookDto b = fetchBookQuietly(order.getBookId());
                    return mapToResponse(order, c, b);
                })
                .toList();
    }

    @Override
    public List<OrderResponseDTO> getOrdersByCustomer(String customerId) {
        CustomerDto customer = fetchCustomerQuietly(customerId);
        return orderRepository.findByCustomerId(customerId).stream()
                .map(order -> {
                    BookDto b = fetchBookQuietly(order.getBookId());
                    return mapToResponse(order, customer, b);
                })
                .toList();
    }

    @Override
    public List<OrderResponseDTO> getOrdersByBook(String bookId) {
        BookDto book = fetchBookQuietly(bookId);
        return orderRepository.findByBookId(bookId).stream()
                .map(order -> {
                    CustomerDto c = fetchCustomerQuietly(order.getCustomerId());
                    return mapToResponse(order, c, book);
                })
                .toList();
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    private CustomerDto fetchCustomerQuietly(String customerId) {
        try {
            return customerServiceClient.getCustomer(customerId);
        } catch (Exception e) {
            log.warn("Could not fetch customer info for ID: {}", customerId);
            return null;
        }
    }

    private BookDto fetchBookQuietly(String bookId) {
        try {
            return bookServiceClient.getBook(bookId);
        } catch (Exception e) {
            log.warn("Could not fetch book info for ID: {}", bookId);
            return null;
        }
    }

    private OrderResponseDTO mapToResponse(Order order, CustomerDto customer, BookDto book) {
        return new OrderResponseDTO(
                order.getId(),
                order.getOrderDate(),
                order.getCustomerId(),
                order.getBookId(),
                order.getQuantity(),
                order.getTotalPrice(),
                customer,
                book
        );
    }
}
