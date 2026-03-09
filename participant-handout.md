# GitHub Copilot Introduction
## Participant Quick Reference

**Workshop:** 3-hour introduction  
**Format:** 4 challenges  

## Today's Challenges

| Challenge | Time | What You'll Do |
|-----------|------|----------------|
| Code Archaeology | 25m | Understand unfamiliar code quickly |
| Test Generation | 25m | Generate comprehensive tests rapidly |
| Technical Debt | 30m | Refactor safely with AI |
| Feature Development | 45m | Build complete features end-to-end |

## The Copilot Mindset

**Copilot IS good at:**  
- Tests, boilerplate, explanations, syntax

**Copilot is NOT:**  
- Replacement for thinking  
- Always correct  
- Understanding your business

**You're in control. Copilot assists. You decide.**

## Before You Start

**Copilot Setup:**
1. Open IDE, check Copilot icon active
2. Type `// function to calculate` + Enter
3. See grey suggestion? You're ready ✓

**Sample Code Setup (Choose One):**

**Java:** Navigate to `java-samples/`, run `mvn clean compile && mvn test`  
**Python:** Navigate to `python-samples/`, run setup commands (see README)

📖 Full setup instructions: [Main README](README.md#before-you-start)

## Challenge 1: Code Archaeology

**Goal:** Understand complex function

**Approaches:**
- Select code → Right-click → "Explain This"
- Chat: "Walk me through this step by step"
- Ask: "What could go wrong?" "Why this approach?"

**Tips:** Have a conversation, ask follow-ups

## Challenge 2: Test Generation

**Goal:** Generate tests with edge cases

**Approaches:**
- Inline: `# Test calculateDiscount with valid inputs` + Enter
- Chat: Select function, `Ctrl+I`, ask for tests
- Menu: Right-click → "Generate Tests"

**Tips:** Be specific about framework, keep function visible

## Challenge 3: Refactoring

**Goal:** Improve code, tests still pass

**Safe workflow:**
1. Tests pass ✓
2. Make ONE small change
3. Run tests
4. Pass → Commit | Fail → Revert
5. Repeat

**Tips:** Small changes, test after each, trust your judgment

## Challenge 4: Feature Development

**Goal:** Build complete feature with tests

**Workflow:**
1. Understand existing code
2. Write tests first (TDD)
3. Implement feature
4. Refactor if needed
5. Verify all tests pass

**Approaches:**
- Chat: "How should I implement [feature]?"
- Inline: Write test comments, let Copilot suggest
- Incremental: One piece at a time, test frequently

**Tips:** Combine all previous skills, work incrementally, focus on quality

## Effective Prompting

**Good:**  
- "Generate pytest tests for calculateDiscount including edge cases"  
- "Refactor using early returns to reduce nesting"  
- "Explain this function step by step"

**Avoid:**  
- "write tests"  
- "make better"  
- "what does this do"

## When to Use Copilot

**Use for:** Tests, boilerplate, explanations, refactoring suggestions  
**Think first:** Architecture, security-critical code, business logic

## After Workshop

**Tomorrow:** Try one thing you learned  
**This week:** Use Copilot daily  
**Get help:** Contact your FDE, join community

---

**Keep this as your quick reference!**