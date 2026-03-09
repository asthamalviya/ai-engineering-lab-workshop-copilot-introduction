"""
Sample code for Test Generation Challenge
"""


def calculate_discount(price, discount_percentage, customer_tier):
    """
    Calculate final price after discount and tier multiplier.
    
    Args:
        price: Original price in GBP
        discount_percentage: Discount as percentage (0-100)
        customer_tier: Customer tier ("gold", "silver", "bronze")
    
    Returns:
        Final price after discount and tier adjustment
    
    Raises:
        ValueError: If price is negative, discount is out of range, or tier is invalid
    """
    if price is None or price < 0:
        raise ValueError("Price must be non-negative")
    
    if discount_percentage < 0 or discount_percentage > 100:
        raise ValueError("Discount must be 0-100")
    
    if customer_tier == "gold":
        multiplier = 0.9  # Gold: additional 10% off
    elif customer_tier == "silver":
        multiplier = 0.95  # Silver: additional 5% off
    elif customer_tier == "bronze":
        multiplier = 1.0  # Bronze: no additional discount
    else:
        raise ValueError(f"Invalid tier: {customer_tier}")
    
    discounted = price * (1 - discount_percentage / 100)
    final_price = discounted * multiplier
    
    return round(final_price, 2)


def main():
    """Example usage"""
    # Example: £100 with 10% discount for gold customer
    result = calculate_discount(100.0, 10.0, "gold")
    print(f"Final price: £{result}")  # Expected: £81.00


if __name__ == "__main__":
    main()


# Challenge: Generate comprehensive tests
# Consider: happy path, edge cases, errors, different tiers
