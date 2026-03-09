# GitHub Copilot Introduction Workshop

A 3-hour hands-on workshop to build confidence with GitHub Copilot through four progressive challenges.

## What You'll Learn

- Generate tests 60-80% faster
- Understand unfamiliar code quickly
- Refactor with confidence
- Build complete features end-to-end
- Apply effective prompting techniques

## Before You Start

### GitHub Copilot Setup

**Prerequisites:**
- GitHub Copilot installed and activated in your IDE (VS Code, IntelliJ, or Visual Studio)
- Basic programming knowledge in at least one language (Python or Java)
- Laptop with development environment ready

**Quick Check:**
1. Open your IDE
2. Look for the Copilot icon (usually in the bottom right)
3. Type a comment like `// function to calculate` and see if you get suggestions
4. If it works, you're ready!

### Sample Code Setup

All sample code has been organised into consolidated projects for easy setup:

#### **Java Samples** (`java-samples/`)

**Prerequisites:**
- Java 11 or higher ([Download JDK](https://adoptium.net/))
- Maven 3.6 or higher ([Download Maven](https://maven.apache.org/download.cgi))

**Setup & Verify:**
```bash
cd java-samples
mvn clean compile
mvn test
```

If compilation succeeds, you're ready! See [java-samples/README.md](java-samples/README.md) for detailed instructions.

#### **Python Samples** (`python-samples/`)

**Prerequisites:**
- Python 3.8 or higher (tested with 3.8-3.11, recommended: 3.11) ([Download Python](https://www.python.org/downloads/))
- pip (comes with Python)

**Setup & Verify:**
```bash
cd python-samples
python -m venv venv
venv\Scripts\activate     # Windows
source venv/bin/activate  # Linux/Mac
pip install -e .
pip install -r requirements.txt
pytest
```

If tests run successfully, you're ready! See [python-samples/README.md](python-samples/README.md) for detailed instructions.

> **💡 Tip:** Set up your chosen language before the workshop starts to save time!

## Workshop Structure

This workshop consists of four progressive challenges. Each challenge builds on the skills from the previous one.

| Challenge | Time | Focus |
|-----------|------|-------|
| [Code Archaeology](challenge-01-code-archaeology/) | 25 mins | Understanding code |
| [Test Generation Sprint](challenge-02-test-generation/) | 25 mins | Rapid test creation |
| [Technical Debt Reduction](challenge-03-refactoring/) | 30 mins | Safe refactoring |
| [Feature Development Sprint](challenge-04-feature-development/) | 45 mins | End-to-end feature delivery |

## How to Use This Workshop

1. **Complete [Setup Guide](SETUP-GUIDE.md)** - Ensure Copilot and sample code are ready (do this BEFORE the workshop!)
2. **Start with the [Participant Handout](participant-handout.md)** - Quick reference guide you can keep open while working
3. **Check the [Glossary](glossary.md)** - Key terms and concepts
4. **Work through each challenge** - Click into each challenge folder for instructions and sample code
5. **Use the playbooks** - Each challenge has a playbook with tips and example prompts

## Materials Included

- [Setup Guide](SETUP-GUIDE.md) - Pre-workshop setup instructions with troubleshooting
- [Participant handout](participant-handout.md) - Quick reference guide
- [Glossary](glossary.md) - AI coding terminology
- 4 challenges with detailed playbooks
- Consolidated sample code projects:
  - [Java samples](java-samples/) - Maven project with all Java challenges
  - [Python samples](python-samples/) - Python package with all Python challenges

## Tips for Success

- **Experiment freely** - You can't break anything
- **Read suggestions carefully** - Copilot assists, you decide
- **Be specific in your prompts** - Better prompts = better results
- **Ask questions** - Your facilitator is here to help

---

**Version:** 1.0  
**Last updated:** February 2026