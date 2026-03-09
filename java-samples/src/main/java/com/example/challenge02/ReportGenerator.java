package com.example.challenge02;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sample code for Code Archaeology Challenge
 * 
 * Sample: Method doing too many things
 * Ask: What responsibilities? How to break up? Edge cases?
 */
public class ReportGenerator {
    
    public String generateReport(List<Transaction> transactions) {
        StringBuilder report = new StringBuilder();
        double total = 0;
        Map<String, Double> categoryTotals = new HashMap<>();
        
        report.append("Report\n");
        
        for (Transaction t : transactions) {
            if (t.getAmount() > 0) {
                total += t.getAmount();
                String cat = t.getCategory() != null ? t.getCategory() : "Uncategorised";
                categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + t.getAmount());
                
                if (t.getAmount() > 1000) {
                    report.append("⚠️ Large: £" + t.getAmount() + "\n");
                }
            }
        }
        
        report.append("\nTotal: £" + total + "\n");
        
        return report.toString();
    }
    
    // Example usage
    public static void main(String[] args) {
        ReportGenerator generator = new ReportGenerator();
        
        List<Transaction> transactions = List.of(
            new Transaction(150.0, "Groceries"),
            new Transaction(1500.0, "Electronics"),
            new Transaction(50.0, "Transport"),
            new Transaction(2000.0, "Electronics")
        );
        
        String report = generator.generateReport(transactions);
        System.out.println(report);
    }
}
