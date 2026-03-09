package com.example.challenge04;

import java.util.Map;

/**
 * Order Processing System
 * Base implementation - extend with new features
 */
public class OrderSystem {
    /**
     * Example usage
     */
    public static void main(String[] args) {
        // Create a customer
        Customer customer = new Customer(
            "John Smith",
            "john.smith@example.com",
            "123 Main St, London"
        );
        
        // Create an order
        Order order = new Order(customer);
        
        // Add some items
        order.addItem(new OrderItem("Widget", 10.00, 5));
        order.addItem(new OrderItem("Gadget", 25.00, 2));
        order.addItem(new OrderItem("Doohickey", 5.00, 10));
        
        // Get summary
        Map<String, Object> summary = order.getSummary();
        System.out.println("Order for " + summary.get("customer"));
        System.out.println("Items: " + summary.get("items") + 
                         " (" + summary.get("totalQuantity") + " total quantity)");
        System.out.printf("Subtotal: £%.2f%n", summary.get("subtotal"));
        System.out.printf("Total: £%.2f%n", summary.get("total"));
        
        // Submit order
        order.submit();
        System.out.println("Status: " + order.getStatus());
    }
}

// TODO: Implement your chosen features here
// Use Copilot to help you:
// 1. Write tests first (JUnit)
// 2. Implement the feature
// 3. Refactor for quality
