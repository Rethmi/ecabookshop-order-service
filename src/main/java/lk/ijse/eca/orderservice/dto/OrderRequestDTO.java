package lk.ijse.eca.orderservice.dto;

import java.time.LocalDate;

public class OrderRequestDTO {
    private LocalDate orderDate;
    private String customerId;
    private String bookId;
    private Integer quantity;

    public OrderRequestDTO() {
    }

    public OrderRequestDTO(LocalDate orderDate, String customerId, String bookId, Integer quantity) {
        this.orderDate = orderDate;
        this.customerId = customerId;
        this.bookId = bookId;
        this.quantity = quantity;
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
}
