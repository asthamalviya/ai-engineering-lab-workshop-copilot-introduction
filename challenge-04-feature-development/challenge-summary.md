# Challenge 4: Feature Development Sprint

**Level:** Intermediate | **Time:** 45 mins | **Focus:** End-to-end feature delivery

## Challenge Summary

Build a complete feature from requirements to tested code. This challenge combines all skills from previous challenges: understanding existing code, writing tests, refactoring, and implementing new functionality.

This reflects real-world work - you're given requirements and an existing codebase, and need to extend it professionally.

## Success Criteria

- Understand the existing codebase structure
- Implement the new feature according to requirements
- Write comprehensive tests for your feature
- Refactor any code that needs improvement
- All tests pass (existing + new)
- Code is production-quality (readable, maintainable)

## The Scenario

You're working on an order processing system. The system currently handles basic orders, but the business wants to add:
- Bulk order discounts
- Priority shipping options
- Order validation rules
- Tax calculation

Your task: Pick ONE feature to implement completely, or implement multiple if time allows.

## Getting Started

1. Read the requirements document in the sample code
2. Explore the existing codebase
3. Understand how it currently works
4. Plan your implementation approach
5. Write tests first (TDD approach)
6. Implement the feature
7. Refactor if needed
8. Verify all tests pass

[View playbook →](playbook-copilot.md)

## Sample Code

Choose your preferred language:
- **Java**: `../java-samples/src/main/java/com/example/challenge04/`
  - Files: `OrderSystem.java`, `Order.java`, `OrderItem.java`, `Customer.java`
  - See [java-samples/README.md](../java-samples/README.md) for setup instructions
  - Run with: `mvn exec:java -Dexec.mainClass="com.example.challenge04.OrderSystem"`
  
- **Python**: `../python-samples/src/challenge04/order_system.py`
  - See [python-samples/README.md](../python-samples/README.md) for setup instructions
  - Run with: `python -m src.challenge04.order_system`

See `sample-code/REQUIREMENTS.md` for feature specifications.

## Why This Challenge Matters

This simulates a real sprint task:
- Work with existing code
- Follow requirements
- Write tests
- Maintain quality
- Deliver incrementally

Teams using this workflow with Copilot report 30-40% faster feature delivery while maintaining code quality.

---

**Evidence:** Development teams report Copilot most valuable when building features, not just generating boilerplate