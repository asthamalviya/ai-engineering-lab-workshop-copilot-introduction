# Challenge 3: Technical Debt Reduction

**Level:** Intermediate | **Time:** 30 mins | **Focus:** Safe refactoring

## Challenge Summary

Refactor messy code whilst ensuring behaviour unchanged. Teams report 10-35% time savings.

## Success Criteria

- Tests exist and pass BEFORE refactoring  
- Implement at least one improvement  
- All tests still pass AFTER  
- Code measurably better  

## Safe Refactoring Workflow

1. Tests pass ✓
2. Make ONE change
3. Run tests
4. Pass → Commit | Fail → Revert
5. Repeat

**NEVER refactor without tests.**

[View playbook →](playbook-copilot.md)

## Sample Code

Choose your preferred language:
- **Java**: `../java-samples/src/main/java/com/example/challenge03/DataService.java`
  - See [java-samples/README.md](../java-samples/README.md) for setup instructions
  - Run with: `mvn exec:java -Dexec.mainClass="com.example.challenge03.DataService"`
  
- **Python**: `../python-samples/src/challenge03/data_transformer.py`
  - See [python-samples/README.md](../python-samples/README.md) for setup instructions
  - Run with: `python -m src.challenge03.data_transformer`

---

**Evidence:** SCA team 10-25% efficiency gains on refactoring