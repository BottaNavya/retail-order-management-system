package com.klu.retailordermanagementsystem.dto;

import java.util.List;

public class CustomerPurchaseDto {

    private Long customerId;
    private String customerName;
    private int totalOrders;
    private double totalSpent;
    private String lastOrderDate;
    private List<String> orderNumbers;

    public CustomerPurchaseDto() {}

    public Long getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public int getTotalOrders() { return totalOrders; }
    public double getTotalSpent() { return totalSpent; }
    public String getLastOrderDate() { return lastOrderDate; }
    public List<String> getOrderNumbers() { return orderNumbers; }

    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }
    public void setTotalSpent(double totalSpent) { this.totalSpent = totalSpent; }
    public void setLastOrderDate(String lastOrderDate) { this.lastOrderDate = lastOrderDate; }
    public void setOrderNumbers(List<String> orderNumbers) { this.orderNumbers = orderNumbers; }
}
