"""
Order Processing System
Base implementation - extend with new features

TODO: Implement your chosen features here
Use Copilot to help you:
1. Write tests first
2. Implement the feature
3. Refactor for quality
"""


class OrderItem:
    """Represents a single item in an order"""
    
    def __init__(self, name, price, quantity):
        self.name = name
        self.price = price
        self.quantity = quantity
    
    def get_total(self):
        """Calculate total price for this item"""
        return self.price * self.quantity


class Customer:
    """Represents a customer placing an order"""
    
    def __init__(self, name, email, address):
        self.name = name
        self.email = email
        self.address = address


class Order:
    """
    Represents a customer order
    
    TODO: Extend this class with new features:
    - Bulk discounts
    - Shipping options
    - Tax calculation
    - Order validation
    """
    
    def __init__(self, customer):
        self.customer = customer
        self.items = []
        self.status = "pending"
        self.order_id = None
    
    def add_item(self, item):
        """Add an item to the order"""
        self.items.append(item)
    
    def get_subtotal(self):
        """Calculate subtotal (sum of all items)"""
        return sum(item.get_total() for item in self.items)
    
    def get_total_quantity(self):
        """Get total number of items across all line items"""
        return sum(item.quantity for item in self.items)
    
    def get_total(self):
        """
        Calculate final order total
        
        TODO: Extend this to include:
        - Bulk discounts
        - Shipping costs
        - Tax calculation
        """
        return self.get_subtotal()
    
    def get_summary(self):
        """
        Generate order summary
        
        TODO: Extend this to show:
        - Discount breakdown
        - Shipping method and cost
        - Tax amount
        """
        summary = {
            'customer': self.customer.name,
            'items': len(self.items),
            'total_quantity': self.get_total_quantity(),
            'subtotal': self.get_subtotal(),
            'total': self.get_total(),
            'status': self.status
        }
        return summary
    
    def submit(self):
        """
        Submit order for processing
        
        TODO: Add validation before submission
        - Check all required fields
        - Validate customer information
        - Ensure items are valid
        """
        self.status = "submitted"
        return True


def main():
    """Example usage"""
    # Create a customer
    customer = Customer(
        name="John Smith",
        email="john.smith@example.com",
        address="123 Main St, London"
    )
    
    # Create an order
    order = Order(customer)
    
    # Add some items
    order.add_item(OrderItem("Widget", 10.00, 5))
    order.add_item(OrderItem("Gadget", 25.00, 2))
    order.add_item(OrderItem("Doohickey", 5.00, 10))
    
    # Get summary
    summary = order.get_summary()
    print(f"Order for {summary['customer']}")
    print(f"Items: {summary['items']} ({summary['total_quantity']} total quantity)")
    print(f"Subtotal: £{summary['subtotal']:.2f}")
    print(f"Total: £{summary['total']:.2f}")
    
    # Submit order
    order.submit()
    print(f"Status: {order.status}")


if __name__ == "__main__":
    main()
