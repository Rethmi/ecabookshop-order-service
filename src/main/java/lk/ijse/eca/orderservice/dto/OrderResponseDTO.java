package lk.ijse.eca.orderservice.dto;

import java.time.LocalDate;

public class OrderResponseDTO {
    private Long id;
    private LocalDate orderDate;
    private String customerId;
    private String bookId;
    private Integer quantity;
    private Double totalPrice;
    private CustomerDto customer;
    private BookDto book;

    public OrderResponseDTO() {
    }

    public OrderResponseDTO(Long id, LocalDate orderDate, String customerId, String bookId, Integer quantity, Double totalPrice, CustomerDto customer, BookDto book) {
        this.id = id;
        this.orderDate = orderDate;
        this.customerId = customerId;
        this.bookId = bookId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.customer = customer;
        this.book = book;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public CustomerDto getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDto customer) {
        this.customer = customer;
    }

    public BookDto getBook() {
        return book;
    }

    public void setBook(BookDto book) {
        this.book = book;
    }
}
