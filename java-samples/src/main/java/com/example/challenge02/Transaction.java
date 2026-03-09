package com.example.challenge02;

/**
 * Represents a financial transaction
 */
public class Transaction {
    private double amount;
    private String category;
    
    public Transaction(double amount, String category) {
        this.amount = amount;
        this.category = category;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    @Override
    public String toString() {
        return "Transaction{amount=" + amount + ", category='" + category + "'}";
    }
}
