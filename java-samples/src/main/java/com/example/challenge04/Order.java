package com.example.challenge04;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer order
 * 
 * TODO: Extend this class with new features:
 * - Bulk discounts
 * - Shipping options
 * - Tax calculation
 * - Order validation
 */
public class Order {
    private Customer customer;
    private List<OrderItem> items;
    private String status;
    private String orderId;
    
    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = "pending";
        this.orderId = null;
    }
    
    public void addItem(OrderItem item) {
        /**
         * Add an item to the order
         */
        items.add(item);
    }
    
    public double getSubtotal() {
        /**
         * Calculate subtotal (sum of all items)
         */
        return items.stream()
                   .mapToDouble(OrderItem::getTotal)
                   .sum();
    }
    
    public int getTotalQuantity() {
        /**
         * Get total number of items across all line items
         */
        return items.stream()
                   .mapToInt(OrderItem::getQuantity)
                   .sum();
    }
    
    public double getTotal() {
        /**
         * Calculate final order total
         * 
         * TODO: Extend this to include:
         * - Bulk discounts
         * - Shipping costs
         * - Tax calculation
         */
        return getSubtotal();
    }
    
    public Map<String, Object> getSummary() {
        /**
         * Generate order summary
         * 
         * TODO: Extend this to show:
         * - Discount breakdown
         * - Shipping method and cost
         * - Tax amount
         */
        Map<String, Object> summary = new HashMap<>();
        summary.put("customer", customer.getName());
        summary.put("items", items.size());
        summary.put("totalQuantity", getTotalQuantity());
        summary.put("subtotal", getSubtotal());
        summary.put("total", getTotal());
        summary.put("status", status);
        return summary;
    }
    
    public boolean submit() {
        /**
         * Submit order for processing
         * 
         * TODO: Add validation before submission
         * - Check all required fields
         * - Validate customer information
         * - Ensure items are valid
         */
        status = "submitted";
        return true;
    }
    
    public String getStatus() {
        return status;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }
}
