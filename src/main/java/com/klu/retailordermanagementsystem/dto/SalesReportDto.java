package com.klu.retailordermanagementsystem.dto;

public class SalesReportDto {

    private String fromDate;
    private String toDate;
    private int totalOrders;
    private int totalItemsSold;
    private double totalRevenue;
    private double averageOrderValue;

    public SalesReportDto() {}

    // Getters
    public String getFromDate() { return fromDate; }
    public String getToDate() { return toDate; }
    public int getTotalOrders() { return totalOrders; }
    public int getTotalItemsSold() { return totalItemsSold; }
    public double getTotalRevenue() { return totalRevenue; }
    public double getAverageOrderValue() { return averageOrderValue; }

    // Setters
    public void setFromDate(String fromDate) { this.fromDate = fromDate; }
    public void setToDate(String toDate) { this.toDate = toDate; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }
    public void setTotalItemsSold(int totalItemsSold) { this.totalItemsSold = totalItemsSold; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }
    public void setAverageOrderValue(double averageOrderValue) { this.averageOrderValue = averageOrderValue; }
}
