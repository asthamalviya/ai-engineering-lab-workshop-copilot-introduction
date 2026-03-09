package com.example.challenge01;

/**
 * Sample code for Test Generation Challenge
 */
public class DiscountCalculator {
    
    /**
     * Calculate final price after discount and tier multiplier.
     * 
     * @param price Original price in GBP
     * @param discountPercentage Discount as percentage (0-100)
     * @param customerTier Customer tier ("gold", "silver", "bronze")
     * @return Final price after discount and tier adjustment
     * @throws IllegalArgumentException if parameters are invalid
     */
    public double calculateDiscount(double price, double discountPercentage, String customerTier) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount must be 0-100");
        }
        
        double multiplier;
        switch (customerTier) {
            case "gold":
                multiplier = 0.9;  // Gold: additional 10% off
                break;
            case "silver":
                multiplier = 0.95;  // Silver: additional 5% off
                break;
            case "bronze":
                multiplier = 1.0;  // Bronze: no additional discount
                break;
            default:
                throw new IllegalArgumentException("Invalid tier: " + customerTier);
        }
        
        double discounted = price * (1 - discountPercentage / 100);
        double finalPrice = discounted * multiplier;
        
        return Math.round(finalPrice * 100.0) / 100.0;
    }
    
    // Example usage
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        
        // Example: £100 with 10% discount for gold customer
        double result = calculator.calculateDiscount(100.0, 10.0, "gold");
        System.out.println("Final price: £" + result);  // Expected: £81.00
    }
}

// Challenge: Generate comprehensive tests
// Consider: happy path, edge cases, errors, different tiers
