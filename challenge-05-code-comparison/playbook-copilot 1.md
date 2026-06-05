# Playbook: Coding Standards with AI Skills

**Time:** 30 minutes hands-on + 5 minutes review

## Overview

This challenge has three steps. You'll generate the same Java class twice — first without any coding standards context, then with the `java-standards` skill — and then ask Copilot to produce an annotated comparison document that maps every difference back to a specific company standard rule. The goal is to see concretely how AI-generated code changes when the tool has access to your organisation's standards.

---

## Step 1: Generate Without Standards (10 minutes)

This simulates an engineer on a new project generating code in a blank repo with no team conventions loaded.

**Step 1.1:** Create a new file

Create a new empty file at:
```
java-samples/src/main/java/com/example/challenge05/InventoryService.java
```

**Step 1.2:** Open Copilot Chat and prompt

Use the following prompt. **Do not** reference the skill file or any standards document:

```
Generate a Java class called InventoryService in the package com.example.challenge05.

It should manage product inventory with these capabilities:
- Add a new product with a name, SKU (String), and initial stock quantity
- Look up a product by its SKU (return null if not found)
- Increase stock for a given SKU by a specified amount
- Decrease stock for a given SKU by a specified amount (throw an exception if it would go negative)
- Return a list of all products that are below a given low-stock threshold

The service should accept a repository dependency for persistence.
Also generate a simple Product class to go with it.
```

**Step 1.3:** Save the output

1. Copy the generated `InventoryService` code into `InventoryService.java`
2. Create `Product.java` in the same directory and paste the generated Product class
3. **Make a copy of both files** — you'll need them for comparison later:
   ```bash
   cp java-samples/src/main/java/com/example/challenge05/InventoryService.java \
      java-samples/src/main/java/com/example/challenge05/InventoryService_step1.java.bak
   cp java-samples/src/main/java/com/example/challenge05/Product.java \
      java-samples/src/main/java/com/example/challenge05/Product_step1.java.bak
   ```

**Step 1.4:** Review what you got

Before moving on, scan the generated code and note:
- Are method parameters marked `final`?
- Is `var` used anywhere?
- Are fields `final` where they could be?
- Does the code return `null` or use `Optional`?
- Are there Javadoc comments?
- Are imports explicit (no wildcards)?
- Are braces used on all control flow blocks?
- Is constructor injection used for the repository?

Keep these observations in mind for the comparison.

---

## Step 2: Generate With Standards (10 minutes)

Now simulate the same task, but this time the engineer has the team's coding standards loaded as context.

**Step 2.1:** Open Copilot Chat with the skill as context

Reference the skill file directly using `#file`:

```
#file:.github/skills/java-standards/SKILL.md

Generate a Java class called InventoryService in the package com.example.challenge05.

It should manage product inventory with these capabilities:
- Add a new product with a name, SKU (String), and initial stock quantity
- Look up a product by its SKU (return null if not found)
- Increase stock for a given SKU by a specified amount
- Decrease stock for a given SKU by a specified amount (throw an exception if it would go negative)
- Return a list of all products that are below a given low-stock threshold

The service should accept a repository dependency for persistence.
Also generate a simple Product class to go with it.

Follow all rules in the referenced skill file.
```

**Step 2.2:** Replace the files

Overwrite `InventoryService.java` and `Product.java` with the newly generated code.

**Step 2.3:** Review what changed

Before comparing, scan the new output. You should notice differences such as:
- All method parameters now declared `final`
- No `var` — explicit types everywhere
- Fields declared `final` where possible
- `Optional<Product>` returned instead of `null`
- Full Javadoc on public classes and methods
- `Objects.requireNonNull` guards on parameters
- Explicit, sorted imports with no wildcards
- Braces on all control flow blocks
- Constructor injection with `final` fields
- Unmodifiable collections returned from public methods

---

## Step 3: Generate an Annotated Comparison Document (10 minutes)

Now use Copilot to produce a structured markdown document that shows every difference between the two outputs, with an annotation explaining which company standard each change addresses.

**Step 3.1:** Make sure all four files are in your workspace

```
java-samples/src/main/java/com/example/challenge05/InventoryService_step1.java   ← Step 1 output
java-samples/src/main/java/com/example/challenge05/InventoryService.java          ← Step 2 output
java-samples/src/main/java/com/example/challenge05/Product_step1.java             ← Step 1 output
java-samples/src/main/java/com/example/challenge05/Product.java                   ← Step 2 output
```

**Step 3.2:** Open Copilot Chat and use this prompt

```
#file:java-samples/src/main/java/com/example/challenge05/InventoryService_step1.java
#file:java-samples/src/main/java/com/example/challenge05/InventoryService.java
#file:java-samples/src/main/java/com/example/challenge05/Product_step1.java
#file:java-samples/src/main/java/com/example/challenge05/Product.java
#file:.github/skills/java-standards/SKILL.md

You have been given five files:
- InventoryService_step1.java — generated without coding standards
- InventoryService.java — generated with the java-standards skill
- Product_step1.java — generated without coding standards
- Product.java — generated with the java-standards skill
- SKILL.md — the company Java coding standards

Create a markdown document that compares the Step 1 and Step 2 outputs.

For each difference found:
1. Show the Step 1 code in a fenced code block labelled "Before"
2. Show the Step 2 code in a fenced code block labelled "After"
3. Add a blockquote annotation explaining exactly which rule from the skill file
   the change addresses and why it matters

Group the differences by standard rule category
(e.g. Parameter Immutability, Null Safety, Javadoc, Imports, etc.).
Include a summary table at the top listing all violations found in Step 1.
```

**Step 3.3:** Save the output as `comparison.md`

Create a new file at `challenge-05-coding-standards/comparison.md` and paste the generated content.

**Step 3.4:** Review the comparison

Walk through `comparison.md` and check:
- Does every "Before" snippet clearly show a standards violation?
- Does every "After" snippet show the compliant version?
- Is each annotation linked to a specific rule?
- Are there any differences you spotted manually that Copilot missed?

If Copilot missed any, add them manually with the same Before/After/annotation format.

---

## What to Look For

Use this table as a guide when reviewing `comparison.md`:

| Standard Rule | Step 1 (Without Skill) | Step 2 (With Skill) |
|---------------|----------------------|---------------------|
| `final` method parameters | Parameters not `final` | All parameters `final` |
| No `var` keyword | May use `var` | Explicit types only |
| `final` fields | Mutable fields | `final` where possible |
| Null safety | Returns `null` | Returns `Optional` |
| Javadoc | Missing or minimal | Full Javadoc with `@param`, `@return`, `@throws` |
| Import style | May use wildcards | Explicit, sorted imports |
| Braces on control flow | May omit for one-liners | Always present |
| Constructor injection | May use field injection | Constructor injection with `final` fields |
| Null guards | No validation | `Objects.requireNonNull` on parameters |
| Collections | Returns mutable lists | Returns unmodifiable lists |

---

## Discussion Points

After completing the comparison:

1. **Pipeline failures** — How many of the Step 1 issues would have been caught by a linter or style check in CI? All of them. That's the pipeline failure the scenario describes.

2. **Review churn** — How many review comments would Step 1 attract versus Step 2? Skills front-load the standards so reviewers can focus on logic, not formatting.

3. **Onboarding** — A new joiner with the skill loaded produces compliant code from day one without reading a 50-page standards document.

4. **Consistency** — Every engineer using the skill gets the same conventions applied, regardless of their familiarity with the codebase.

---

## Effective Prompts

**Step 1 (without skill):**
- "Generate a Java service class for inventory management" — deliberately generic, no standards context

**Step 2 (with skill):**
- `#file:.github/skills/java-standards/SKILL.md Generate an InventoryService following all rules in this file` — provides full standards context

---

## Troubleshooting

**Output looks the same in both steps:** Ensure you did not have the skill file open or referenced in Step 1. Start a fresh Copilot Chat session for Step 1.

**Step 2 output still has violations:** Ask Copilot to review against the skill: `#file:.github/skills/java-standards/SKILL.md Review this code against all rules and fix any violations`

**Diff shows no changes:** Confirm you saved the Step 1 backup before overwriting with Step 2 output.

**comparison.md is too generic:** If Copilot produces vague annotations, refine the prompt: `Be specific — quote the exact rule name from the SKILL.md for each annotation`

**Copilot missed differences:** Manually inspect the files and add any missed Before/After blocks to comparison.md by hand, then ask: `Are there any other violations in InventoryService_step1.java or Product_step1.java that aren't covered yet?`

---

**Version:** 1.0 | **Last updated:** June 2026
