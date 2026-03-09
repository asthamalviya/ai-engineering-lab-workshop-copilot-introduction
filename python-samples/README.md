# Copilot Workshop - Python Samples

This is a consolidated Python project containing all Python sample code for the Copilot Introduction Workshop challenges.

## Project Structure

```
python-samples/
├── pyproject.toml                          # Project configuration
├── setup.py                                # Setup configuration
├── requirements.txt                        # Dependencies
├── src/
│   ├── challenge01/                       # Test Generation Challenge
│   │   └── discount_calculator.py
│   ├── challenge02/                       # Code Archaeology Challenge
│   │   └── data_processor.py
│   ├── challenge03/                       # Refactoring Challenge
│   │   └── data_transformer.py
│   └── challenge04/                       # Feature Development Challenge
│       └── order_system.py
├── tests/
│   ├── challenge01/                       # Tests for challenge 01
│   ├── challenge02/                       # Tests for challenge 02
│   ├── challenge03/                       # Tests for challenge 03
│   └── challenge04/                       # Tests for challenge 04
└── README.md                              # This file
```

## Requirements

- Python 3.8 or higher (tested with Python 3.8, 3.9, 3.10, and 3.11)
- pip (Python package installer)

## Setup

### 1. Create a Virtual Environment (Recommended)

```bash
# Navigate to the project directory
cd python-samples

# Create virtual environment
python -m venv venv

# Activate virtual environment
# On Windows:
venv\Scripts\activate
# On Linux/Mac:
source venv/bin/activate
```

### 2. Install Dependencies

```bash
# Install the package in development mode
pip install -e .

# Install development dependencies (testing, linting)
pip install -r requirements.txt
```

## Running Individual Challenges

Each challenge has a main section that can be executed:

### Challenge 01: Discount Calculator

```bash
python -m src.challenge01.discount_calculator
```

### Challenge 02: Data Processor

```bash
python -m src.challenge02.data_processor
```

### Challenge 03: Data Transformer

```bash
python -m src.challenge03.data_transformer
```

### Challenge 04: Order System

```bash
python -m src.challenge04.order_system
```

## Running Tests

```bash
# Run all tests
pytest

# Run tests with coverage
pytest --cov=src --cov-report=html

# Run tests for a specific challenge
pytest tests/challenge01/

# Run tests in verbose mode
pytest -v
```

## Code Quality Tools

```bash
# Format code with Black
black src/ tests/

# Check code style with flake8
flake8 src/ tests/

# Type checking with mypy
mypy src/
```

## Challenge Descriptions

### Challenge 01: Test Generation

**Focus**: Generating comprehensive unit tests

**Files**: `discount_calculator.py`

**Goal**: Generate tests covering happy paths, edge cases, error handling, and different customer tiers.

**Key Areas to Test**:
- Valid inputs with different customer tiers
- Boundary values (0, 100)
- Invalid parameters (negative prices, out-of-range discounts, invalid tiers)
- Rounding behaviour

### Challenge 02: Code Archaeology

**Focus**: Understanding and documenting cryptic legacy code

**Files**: `data_processor.py`

**Goal**: Understand what the code does and identify issues.

**Questions to Answer**:
1. What does this code do?
2. What do the cryptic variable names mean? (`recs`, `cfg`, `res`, `t`, `s`, `v`, etc.)
3. What edge cases might break this code?
4. How should this be refactored for clarity?

### Challenge 03: Refactoring

**Focus**: Breaking up complex functions and improving code structure

**Files**: `data_transformer.py`

**Goal**: Refactor the long `transform_and_analyse_data` function.

**Key Issues**:
- Function does too many things (transformation, filtering, statistics)
- Could be broken into smaller, focused functions
- Variable names could be more descriptive
- Separation of concerns needed

**Suggested Refactoring**:
- Extract validation logic
- Separate transformation from statistics
- Create dedicated functions for filtering
- Improve error handling

### Challenge 04: Feature Development

**Focus**: Extending existing code with new features

**Files**: `order_system.py`

**Goal**: Implement new features such as:
- Bulk discounts (e.g., 10% off orders over £100)
- Shipping options and costs (standard, express)
- Tax calculation (e.g., 20% VAT)
- Order validation (customer info, items, quantities)

**Approach**:
1. Write tests first (TDD approach)
2. Implement the feature
3. Refactor for quality

## Development Workflow

1. **Activate Virtual Environment**
   ```bash
   # Windows: venv\Scripts\activate
   # Linux/Mac: source venv/bin/activate
   ```

2. **Make Changes** to source files in `src/`

3. **Write Tests** in corresponding `tests/` directories

4. **Run Tests**
   ```bash
   pytest
   ```

5. **Format Code**
   ```bash
   black src/ tests/
   ```

6. **Check Code Quality**
   ```bash
   flake8 src/ tests/
   ```

## Project Details

- **Package Name**: `copilot-workshop-samples`
- **Version**: `1.0.0`
- **Python Version**: 3.8+ (fully tested with 3.8, 3.9, 3.10, and 3.11)
- **Test Framework**: pytest
- **Code Formatter**: Black
- **Linter**: flake8
- **Type Checker**: mypy

## Tips for Working with This Project

1. **IDE Integration**: Most Python IDEs (PyCharm, VS Code) will automatically detect the virtual environment
2. **Package Organisation**: Each challenge is in its own package with `__init__.py` files
3. **Import Paths**: Use absolute imports from the `src` package (e.g., `from challenge01.discount_calculator import calculate_discount`)
4. **Testing**: Place test files in the corresponding `tests/challengeXX/` directory
5. **Running from IDE**: Configure your IDE to use the virtual environment's Python interpreter

## Common Commands Reference

```bash
# Setup
python -m venv venv
venv\Scripts\activate  # Windows
pip install -e .
pip install -r requirements.txt

# Running
python -m src.challenge01.discount_calculator
python -m src.challenge02.data_processor
python -m src.challenge03.data_transformer
python -m src.challenge04.order_system

# Testing
pytest                           # Run all tests
pytest -v                        # Verbose output
pytest --cov=src                # With coverage
pytest tests/challenge01/       # Specific challenge

# Code Quality
black src/ tests/               # Format code
flake8 src/ tests/              # Lint code
mypy src/                       # Type checking
```

## Deactivating Virtual Environment

When you're done working:

```bash
deactivate
```
