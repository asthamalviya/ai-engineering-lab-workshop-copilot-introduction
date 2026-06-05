# Challenge 5: Coding Standards with AI Skills

**Level:** Intermediate | **Time:** 35 mins | **Focus:** Enforcing company standards through AI context

## Challenge Summary

Experience the difference between generating Java code with and without company coding standards. This challenge simulates a real-world scenario: an engineer joins a new project, spins up code with an AI tool, and it works locally — but fails the CI/CD pipeline because it doesn't conform to the organisation's coding standards.

You'll generate the same feature twice — once without the standards skill, and once with it — then compare the output side by side.

## The Scenario

You've just joined a team and picked up your first ticket:

> **TICKET-4521: Create an Inventory Management Service**
>
> Build a service class that manages product inventory. The service should:
> - Add new products with a name, SKU, and initial stock quantity
> - Look up a product by its SKU
> - Increase or decrease stock for a given SKU
> - Return a list of all products that are low in stock (below a configurable threshold)
> - Prevent stock from going negative
>
> The service should use an injected repository for persistence.

You generate the code with Copilot, it compiles, tests pass locally — but when you push, the pipeline fails with dozens of style violations. The team uses a strict set of Java coding standards enforced in CI.

## Success Criteria

- Generate a working `InventoryService` class **without** the coding standards skill
- Generate the same class **with** the `java-standards` skill as context
- Use Copilot to produce an annotated `comparison.md` that documents every difference
- Identify at least five distinct standards violations fixed between Step 1 and Step 2
- Understand how skills provide consistent, standards-compliant code from the start

## Getting Started

1. Read the ticket requirements above
2. Complete **Step 1** — generate code without the standards skill and save the output
3. Complete **Step 2** — regenerate with the `java-standards` skill as context
4. Complete **Step 3** — ask Copilot to produce an annotated comparison markdown between the two outputs
5. Review `comparison.md` and walk through the annotations

[View playbook →](playbook-copilot.md)

## Why This Challenge Matters

Without shared context, AI tools generate code that "works" but doesn't meet team conventions. Engineers then spend time manually fixing style issues or failing pipeline runs. By embedding coding standards as a skill, every team member gets compliant code from the first generation — reducing review churn, pipeline failures, and onboarding friction.

---

**Evidence:** Teams report that embedding coding standards as AI context eliminates the most common first-PR feedback cycle for new joiners
