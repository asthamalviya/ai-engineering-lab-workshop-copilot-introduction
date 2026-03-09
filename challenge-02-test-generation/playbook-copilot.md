# Playbook: Test Generation with GitHub Copilot

**Time:** 20 minutes hands-on

## Language Options

Choose your preferred language:
- **Python** - See `../python-samples/src/challenge01/` (pytest)
- **Java** - See `../java-samples/src/main/java/com/example/challenge01/` (JUnit 5)

The approaches below work for both languages - just adapt the syntax.

## Approach 1: Inline Comments (7 mins)

**Step 1:** Create test file with imports
**For Python:**
```python
import pytest
from calculator import calculate_discount
```

**For Java:**
```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountCalculatorTest {
    // Test methods will go here
}
```

**Step 2:** Write comment describing test
```
# Test calculateDiscount with valid inputs
```

Press Enter. Copilot suggests complete test.

**Step 3:** Review and accept (Tab) or reject (Esc)

**Step 4:** Continue with more tests
```python
# Test calculateDiscount with null values
# Test calculateDiscount with negative price
```

---

## Approach 2: Copilot Chat (5 mins)

**Step 1:** Select function to test

**Step 2:** Open Chat (`Ctrl+I` or `Cmd+I`)

**Step 3:** Ask (adapt for your language):

**For Python:**
```
Generate comprehensive unit tests for this function, including:
- Happy path tests
- Edge cases (null, empty, boundary values)
- Error scenarios
Use pytest framework
```

**For Java:**
```
Generate comprehensive unit tests for this function, including:
- Happy path tests
- Edge cases (null, boundary values)
- Error scenarios
Use JUnit 5
```

**Step 4:** Review generated tests

**Step 5:** Ask follow-ups:
```
Add tests for when customer_tier is invalid
What edge cases am I missing?
```

---

## Approach 3: Context Menu (3 mins)

**Step 1:** Right-click function

**Step 2:** Select "Copilot" → "Generate Tests"

**Step 3:** Review generated test file

**Step 4:** Modify as needed

---

## Effective Prompts

**Good examples:**
- Python: "Generate pytest tests for calculateDiscount including edge cases"
- Java: "Generate JUnit 5 tests for calculateDiscount including boundary values and error scenarios"

**Bad:** "write tests"

## Troubleshooting

**No suggestions:** Check context, file naming  
**Weak assertions:** Ask "make assertions more specific"  
**Missing edge cases:** Add domain-specific cases manually

---

**Version:** 1.0 | **Last updated:** February 2026