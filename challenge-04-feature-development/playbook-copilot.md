# Playbook: Feature Development with GitHub Copilot

**Time:** 40 minutes hands-on + 5 minutes review

## Overview

This challenge simulates real sprint work: extending an existing system with new features. You'll use all the skills from previous challenges plus plan and implement a complete feature.

## Recommended Approach

### Phase 1: Understand (5 minutes)

**Step 1:** Read the existing code
- Use Copilot Chat to explain the structure
- Ask: "Explain how this order system works"
- Understand the classes and their relationships

**Step 2:** Review requirements
- Read `challenge-summary.md` carefully
- Choose ONE feature to implement
- Understand acceptance criteria

**Step 3:** Ask Copilot for design help
```
How should I implement bulk discount calculation in this order system?
What's the best place to add tax calculation?
```

---

### Phase 2: Test First (10 minutes)

**Step 1:** Create test file

For Python:
```python
import pytest
from challenge04.order_system import Order, OrderItem, Customer
```

For Java:
```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.example.challenge04.*;
```

**Step 2:** Write test for happy path

Use comments to guide Copilot:
```python
# Test: Bulk discount of 10% applied for 50 items
def test_bulk_discount_50_items():
    # Setup: Create order with 50 items
    # Expected: 10% discount applied
    # Assert: discount amount and final total
```

**Step 3:** Write test for edge cases
```python
# Test: No discount for 9 items (under threshold)
# Test: Discount boundary at exactly 10 items
# Test: Maximum discount for 100+ items
```

**Step 4:** Write test for error cases
```python
# Test: Negative quantity rejected
# Test: Zero price rejected
# Test: Missing customer information
```

---

### Phase 3: Implement (20 minutes)

**Step 1:** Start with simple implementation

Add method stubs:
```python
def calculate_bulk_discount(self):
    """Calculate discount based on total quantity"""
    # Let Copilot suggest implementation
```

**Step 2:** Use Copilot inline suggestions
- Write comment describing what you need
- Press Enter and let Copilot suggest
- Review and accept/modify

**Step 3:** Use Copilot Chat for complex logic
```
Generate the logic for calculating bulk discounts:
- 10-49 items: 5%
- 50-99 items: 10%
- 100+ items: 15%
Return both discount percentage and amount
```

**Step 4:** Integrate with existing code
- Update `get_total()` method
- Update `get_summary()` method
- Ensure backward compatibility

**Step 5:** Run tests frequently
```bash
# Python
pytest tests/challenge04/

# Java
mvn test
```

---

### Phase 4: Refactor (10 minutes)

**Step 1:** Review your code
Ask Copilot:
```
Review this code for improvements
Are there any code smells here?
How can I make this more maintainable?
```

**Step 2:** Extract complex logic
- Look for long methods
- Extract helper functions
- Use meaningful names

**Step 3:** Add documentation
Ask Copilot:
```
Add docstring explaining how bulk discounts work
```

**Step 4:** Final test run
- All tests should pass
- No warnings or errors
- Code is readable

---

## Effective Prompts for This Challenge

### Design Phase
**Good:**
- "What's the best way to structure discount calculation in an order class?"
- "Should shipping costs be calculated before or after discounts?"
- "How do I validate email format in [language]?"

**Bad:**
- "write code"
- "fix this"

### Implementation Phase
**Good:**
- "Generate method to calculate tax at 20% of subtotal after discounts"
- "Implement validation that checks customer has name, email, and address"
- "Add shipping cost based on method: standard £5, express £15, overnight £30"

**Bad:**
- "make it work"
- "add feature"

### Testing Phase
**Good:**
- "Generate pytest tests for bulk discount edge cases including boundaries"
- "Write JUnit test that verifies tax calculation with multiple scenarios"
- "Create test for order validation with missing customer data"

**Bad:**
- "test it"
- "write tests"

---

## Common Patterns

### Pattern 1: TDD Cycle
```
1. Write failing test
2. Run test (should fail - red)
3. Write minimal code to pass (green)
4. Refactor (keep it green)
5. Repeat
```

### Pattern 2: Feature Toggle
If implementing multiple features, add them one at a time:
```python
def get_total(self):
    subtotal = self.get_subtotal()
    
    # Feature 1: Apply bulk discount
    if hasattr(self, 'calculate_bulk_discount'):
        subtotal -= self.calculate_bulk_discount()
    
    # Feature 2: Add tax
    if hasattr(self, 'calculate_tax'):
        tax = self.calculate_tax(subtotal)
    
    # Feature 3: Add shipping
    if hasattr(self, 'calculate_shipping'):
        shipping = self.calculate_shipping()
    
    return subtotal + tax + shipping
```

### Pattern 3: Validation
Use guard clauses:
```python
def validate_order(self):
    """Validate order before submission"""
    if not self.items:
        raise ValueError("Order must contain at least one item")
    
    if not self.customer.email or '@' not in self.customer.email:
        raise ValueError("Valid customer email required")
    
    for item in self.items:
        if item.price <= 0:
            raise ValueError(f"Invalid price for {item.name}")
        if item.quantity <= 0:
            raise ValueError(f"Invalid quantity for {item.name}")
    
    return True
```

---

## Troubleshooting

**Tests won't run:**
- Check test file naming (test_*.py for Python, *Test.java for Java)
- Verify imports are correct
- Ensure test framework installed (pytest for Python, JUnit 5 for Java)

**Copilot not suggesting:**
- Add more context in comments
- Break down into smaller steps
- Try Copilot Chat instead

**Feature not working:**
- Step through with print statements or debugger
- Ask Copilot: "Debug this function - what's wrong?"
- Revert to last working version and try again

**All tests passing but feature doesn't work:**
- Your tests might not cover the right scenarios
- Ask Copilot: "What edge cases am I missing for [feature]?"
- Manually test the example usage

---

## Success Checklist

Before you finish:
- [ ] All existing tests still pass
- [ ] New tests written and passing
- [ ] Feature works according to requirements
- [ ] Code is readable and well-named
- [ ] Edge cases handled
- [ ] Error cases handled gracefully
- [ ] Documentation/comments added
- [ ] No obvious code smells
- [ ] You can explain how it works

---

## Time Management

If running short on time:
- **30 minutes left:** Focus on ONE feature only
- **20 minutes left:** Skip refactoring, just get it working
- **10 minutes left:** Implement minimum viable version, write basic tests
- **5 minutes left:** Document what you did and what's left

---

## Stretch Goals

If you finish early:

1. **Implement a second feature** and make them work together
2. **Add logging** to track important events
3. **Create order history** tracking
4. **Build a CLI** to interact with the system
5. **Add persistence** to save/load orders
6. **Create API endpoints** (if applicable)

---

## Learn More

After the challenge:
- Review what Copilot suggested vs. what you kept
- Ask Copilot to explain any code you don't fully understand
- Consider how you'd extend this for production
- Think about what tests you'd add for real deployment
