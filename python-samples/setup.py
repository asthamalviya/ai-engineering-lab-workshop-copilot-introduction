"""Setup configuration for Copilot Workshop Python Samples"""
from setuptools import setup, find_packages

setup(
    name="copilot-workshop-samples",
    version="1.0.0",
    description="Consolidated Python sample code for all Copilot Introduction Workshop challenges",
    packages=find_packages(where="src"),
    package_dir={"": "src"},
    python_requires=">=3.8",
)
