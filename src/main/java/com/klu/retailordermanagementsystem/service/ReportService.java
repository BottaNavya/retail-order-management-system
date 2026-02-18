package com.klu.retailordermanagementsystem.service;

import com.klu.retailordermanagementsystem.model.Order;
import com.klu.retailordermanagementsystem.model.OrderItem;
import com.klu.retailordermanagementsystem.dto.SalesReportDto;
import com.klu.retailordermanagementsystem.repository.OrderRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final OrderRepository orderRepository;

    public ReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public SalesReportDto getSalesReport(String from, String to) {

        LocalDateTime start = LocalDate.parse(from).atStartOfDay();
        LocalDateTime end = LocalDate.parse(to).atTime(23, 59, 59);

        List<Order> orders =
                orderRepository.findByOrderDateBetween(start, end);

        int totalOrders = orders.size();
        int totalItems = 0;
        double totalRevenue = 0;

        for (Order order : orders) {
            totalRevenue += order.getTotalAmount().doubleValue();

            for (OrderItem item : order.getOrderItems()) {
                totalItems += item.getQuantity();
            }
        }

        double avg = totalOrders == 0 ? 0 :
                totalRevenue / totalOrders;

        SalesReportDto dto = new SalesReportDto();
        dto.setFromDate(from);
        dto.setToDate(to);
        dto.setTotalOrders(totalOrders);
        dto.setTotalItemsSold(totalItems);
        dto.setTotalRevenue(totalRevenue);
        dto.setAverageOrderValue(avg);

        return dto;
    }
}
