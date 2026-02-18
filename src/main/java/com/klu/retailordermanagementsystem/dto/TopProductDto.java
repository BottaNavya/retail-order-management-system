package com.klu.retailordermanagementsystem.dto;

public class TopProductDto {

    private Long productId;
    private String productCode;
    private String productName;
    private String categoryName;
    private int totalQuantitySold;
    private double totalRevenue;

    public TopProductDto() {}

    public Long getProductId() { return productId; }
    public String getProductCode() { return productCode; }
    public String getProductName() { return productName; }
    public String getCategoryName() { return categoryName; }
    public int getTotalQuantitySold() { return totalQuantitySold; }
    public double getTotalRevenue() { return totalRevenue; }

    public void setProductId(Long productId) { this.productId = productId; }
    public void setProductCode(String productCode) { this.productCode = productCode; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public void setTotalQuantitySold(int totalQuantitySold) { this.totalQuantitySold = totalQuantitySold; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }
}
