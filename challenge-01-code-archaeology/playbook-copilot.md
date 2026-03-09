# Playbook: Code Archaeology with GitHub Copilot

**Time:** 20 minutes hands-on

## Approach 1: Direct Explanation (5 mins)

**Step 1:** Select complex code

**Step 2:** Right-click → "Copilot" → "Explain This" (For IntelliJ)

**Step 3:** Review explanation

**Step 4:** Ask follow-ups:

```
Why was this approach chosen?
What could go wrong?
What edge cases aren't handled?
```
---

## Approach 2: Step-by-Step Walkthrough (7 mins)

**Step 1:** Open Copilot Chat

**Step 2:** Select code

**Step 3:** Ask:
```
Walk me through this code step by step, explaining:

What each variable represents
What each conditional checks
What gets returned and why
```

**Step 4:** Ask about specific lines:

```
What does line [line_number] do?
Why is there a try-catch here?
```

---

## Approach 3: Comparative Analysis (5 mins)

Ask:
```
Are there better ways to implement this?
What design pattern is this using?
What are the tradeoffs of this approach?
```

---

## Effective Prompts

**Good:** "Explain this function step by step"  
**Good:** "What could go wrong with this implementation?"  
**Bad:** "what does this do"

## Troubleshooting

**Too generic:** Add more context, ask follow-ups  
**Wrong explanation:** Verify with tests, ask "Are you sure?"  
**Still don't understand:** Break into smaller pieces

---

**Version:** 1.0 | **Last updated:** February 2026