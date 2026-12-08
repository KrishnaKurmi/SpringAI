package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Orders {

    @Id
    private String orderId;

    private String customerName;

    private String productName;

    private String orderStatus;

    private LocalDate orderDate;

    private Boolean canCancel;


    public Orders() {
    }

    public Orders(String orderId, String customerName, String productName, String orderStatus, LocalDate orderDate, Boolean canCancel) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
        this.canCancel = canCancel;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public Boolean getCanCancel() {
        return canCancel;
    }

    public void setCanCancel(Boolean canCancel) {
        this.canCancel = canCancel;
    }
}
