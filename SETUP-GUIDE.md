# Workshop Setup Guide

**⏱️ Allow 15-20 minutes for setup before the workshop**

Complete these steps to ensure you're ready for the workshop. You only need to set up ONE language (Java OR Python).

## Step 1: GitHub Copilot

### Verify Copilot is Active

1. Open your IDE (VS Code, IntelliJ, or Visual Studio)
2. Look for the Copilot icon in the bottom status bar
3. Create a new file and type: `// function to calculate the sum of two numbers`
4. Press Enter and wait a moment
5. You should see a grey inline suggestion appear

✅ **If you see suggestions, Copilot is working!**

❌ **If not, you need to:**
- Install the GitHub Copilot extension/plugin
- Sign in with your GitHub account
- Ensure your Copilot subscription is active

## Step 2: Choose Your Language

Pick ONE language to work with during the workshop:

### Option A: Java Setup

#### Prerequisites

- **Java Development Kit (JDK) 11 or higher**
  - Check: `java -version`
  - Download: https://adoptium.net/
  
- **Maven 3.6 or higher**
  - Check: `mvn -version`
  - Download: https://maven.apache.org/download.cgi
  - Add to PATH if needed

#### Verify Java Setup

```bash
cd copilot-introduction/java-samples

# Compile the project
mvn clean compile

# Run tests
mvn test

# Run an example
mvn exec:java -Dexec.mainClass="com.example.challenge01.DiscountCalculator"
```

✅ **Success indicators:**
- `BUILD SUCCESS` appears
- Tests run and pass
- Example prints output: "Final price: £81.0"

❌ **Common issues:**
- `mvn: command not found` → Maven not installed or not in PATH
- `JAVA_HOME is not set` → Set JAVA_HOME environment variable
- Compilation errors → Check Java version is 11+

📖 **Detailed help:** See [java-samples/README.md](java-samples/README.md)

---

### Option B: Python Setup

#### Prerequisites

- **Python 3.8 or higher** (tested with 3.8, 3.9, 3.10, and 3.11)
  - Check: `python --version` or `python3 --version`
  - Download: https://www.python.org/downloads/
  - Ensure pip is installed: `pip --version`
  - **Recommended:** Python 3.11 for best performance

#### Verify Python Setup

```bash
cd copilot-introduction/python-samples

# Create virtual environment
python -m venv venv

# Activate virtual environment
# Windows:
venv\Scripts\activate
# Linux/Mac:
source venv/bin/activate

# Install the package
pip install -e .

# Install development dependencies
pip install -r requirements.txt

# Run tests
pytest

# Run an example
python -m src.challenge01.discount_calculator
```

✅ **Success indicators:**
- Virtual environment activates (you see `(venv)` in terminal)
- Dependencies install without errors
- Tests run and pass
- Example prints output: "Final price: £81.0"

❌ **Common issues:**
- `python: command not found` → Python not installed or not in PATH
- `pip: command not found` → Reinstall Python with pip option
- Module import errors → Ensure you activated the virtual environment

📖 **Detailed help:** See [python-samples/README.md](python-samples/README.md)

---

## Step 3: IDE Configuration

### Recommended IDE Settings

**VS Code:**
- Install language extensions (Java Extension Pack or Python extension)
- Enable Copilot inline suggestions
- Set up terminal to use your virtual environment (Python)

**IntelliJ IDEA:**
- Ensure Maven/Gradle integration is enabled (Java)
- Install Python plugin (if using Python)
- Enable GitHub Copilot plugin

**Visual Studio:**
- Install necessary workloads
- Enable GitHub Copilot extension

## Step 4: Test Your Setup

Complete this quick test to confirm everything works:

1. **Open the sample code**
   - Java: `java-samples/src/main/java/com/example/challenge01/DiscountCalculator.java`
   - Python: `python-samples/src/challenge01/discount_calculator.py`

2. **Add a comment** above the main function:
   ```
   // Test function to verify Copilot is working
   ```
   or
   ```python
   # Test function to verify Copilot is working
   ```

3. **Wait for suggestion** - Copilot should suggest code

4. **Run the file** using the commands from Step 2

✅ **You're ready if:**
- Copilot provides suggestions
- Code compiles/runs without errors
- Tests pass

## Troubleshooting

### Copilot Not Working

- **Check subscription**: Go to github.com/settings/copilot
- **Restart IDE**: Sometimes a restart activates Copilot
- **Check firewall**: Ensure Copilot can connect to GitHub

### Java Issues

- **Maven not found**: Add Maven's `bin` directory to your PATH
- **Wrong Java version**: Use `java -version` to check, download correct version
- **JAVA_HOME**: Set environment variable to your JDK installation path

### Python Issues

- **Wrong Python version**: Use `python3` instead of `python` on some systems
- **Virtual environment not activating**: Check the activation command for your OS
- **Import errors**: Ensure you're in the correct directory and venv is active

## Getting Help

**During setup:**
- Check the language-specific README files
- Search error messages online
- Ask your facilitator before the workshop starts

**During workshop:**
- Your facilitator will help with any issues
- Focus on learning Copilot, not debugging setup

## Quick Reference Card

Print or keep this open during setup:

```
JAVA SETUP CHECKLIST:
□ Java 11+ installed (java -version)
□ Maven 3.6+ installed (mvn -version)
□ cd java-samples
□ mvn clean compile → BUILD SUCCESS
□ mvn test → All tests pass
□ Copilot shows suggestions

PYTHON SETUP CHECKLIST:
□ Python 3.8-3.11 installed (python --version)
□ pip installed (pip --version)
□ cd python-samples
□ python -m venv venv
□ Activate venv → (venv) appears
□ pip install -e .
□ pip install -r requirements.txt
□ pytest → All tests pass
□ Copilot shows suggestions
```

---

**✨ Once you complete these steps, you're ready for the workshop!**

**Next:** Review [participant-handout.md](participant-handout.md) for quick reference during the workshop.
