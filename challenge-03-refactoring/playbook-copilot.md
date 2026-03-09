# Playbook: Technical Debt Reduction with GitHub Copilot

**Time:** 25 minutes hands-on

## Safety First

Always follow this cycle:
1. Tests pass ✓
2. ONE small change
3. Run tests
4. Pass → Commit | Fail → Revert

## Approach 1: Ask for Suggestions (10 mins)

**Step 1:** Ensure tests pass

**Step 2:** Select code to refactor

**Step 3:** Open Chat, ask:

```
Suggest refactorings to improve readability while maintaining behaviour
```

Or specific:

```
Reduce nesting depth
Extract duplicate logic
Improve variable names
```

**Step 4:** Review each suggestion

**Step 5:** Implement ONE change

**Step 6:** Run tests immediately

**Step 7:** Commit if pass, otherwise revert

---

## Common Refactorings

| Smell | Prompt |
|-------|--------|
| Long function | "Break into smaller functions" |
| Deep nesting | "Simplify with early returns" |
| Poor names | "Suggest descriptive names" |
| Duplicates | "Extract common logic" |

## Effective Prompts

**Good:** "Reduce nesting and improve names"  
**Bad:** "make better"

## Troubleshooting

**Tests fail:** Revert, smaller change  
**Suggestion worse:** Reject, ask for alternatives  
**Not sure if better:** Is it clearer? More testable?

---

**Version:** 1.0 | **Last updated:** February 2026