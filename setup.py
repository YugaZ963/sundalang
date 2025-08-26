#!/usr/bin/env python3
"""
Setup script untuk SundaLang
Menginstal dependencies dan menyiapkan environment
"""

import os
import sys
import subprocess
from pathlib import Path

def install_requirements():
    """Install Python requirements"""
    print("Installing Python requirements...")
    try:
        subprocess.check_call([sys.executable, "-m", "pip", "install", "-r", "requirements.txt"])
        print("✓ Python requirements installed successfully")
        return True
    except subprocess.CalledProcessError as e:
        print(f"✗ Failed to install requirements: {e}")
        return False

def check_java():
    """Check if Java is installed"""
    print("Checking Java installation...")
    try:
        result = subprocess.run(["java", "-version"], capture_output=True, text=True)
        if result.returncode == 0:
            print("✓ Java is installed")
            return True
        else:
            print("✗ Java not found")
            return False
    except FileNotFoundError:
        print("✗ Java not found in PATH")
        return False

def check_javac():
    """Check if javac (Java compiler) is installed"""
    print("Checking Java compiler...")
    try:
        result = subprocess.run(["javac", "-version"], capture_output=True, text=True)
        if result.returncode == 0:
            print("✓ Java compiler (javac) is available")
            return True
        else:
            print("✗ Java compiler not found")
            return False
    except FileNotFoundError:
        print("✗ Java compiler not found in PATH")
        return False

def setup_directories():
    """Create necessary directories"""
    print("Setting up directories...")
    directories = ["output", "build", "dist", "docs/build"]
    
    for dir_name in directories:
        Path(dir_name).mkdir(parents=True, exist_ok=True)
        print(f"✓ Created directory: {dir_name}")

def create_launcher_script():
    """Create launcher script for SundaLang"""
    print("Creating launcher script...")
    
    # Windows batch script
    batch_content = '''@echo off
REM SundaLang Transpiler Launcher
REM Usage: sundalang input.sunda [output.java]

set SCRIPT_DIR=%~dp0
python "%SCRIPT_DIR%src\sundalang_transpiler.py" %*
'''
    
    with open("sundalang.bat", "w") as f:
        f.write(batch_content)
    
    # Unix shell script
    shell_content = '''#!/bin/bash
# SundaLang Transpiler Launcher
# Usage: ./sundalang input.sunda [output.java]

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
python3 "$SCRIPT_DIR/src/sundalang_transpiler.py" "$@"
'''
    
    with open("sundalang", "w") as f:
        f.write(shell_content)
    
    # Make shell script executable on Unix systems
    if os.name != 'nt':
        os.chmod("sundalang", 0o755)
    
    print("✓ Created launcher scripts: sundalang.bat (Windows), sundalang (Unix)")

def create_vscode_extension_config():
    """Create basic VSCode extension configuration"""
    print("Creating VSCode configuration...")
    
    vscode_dir = Path(".vscode")
    vscode_dir.mkdir(exist_ok=True)
    
    # Language configuration
    language_config = {
        "comments": {
            "lineComment": "//",
            "blockComment": ["/*", "*/"]
        },
        "brackets": [
            ["{", "}"],
            ["[", "]"],
            ["(", ")"]
        ],
        "autoClosingPairs": [
            {"open": "{", "close": "}"},
            {"open": "[", "close": "]"},
            {"open": "(", "close": ")"},
            {"open": '"', "close": '"', "notIn": ["string"]},
            {"open": "'", "close": "'", "notIn": ["string", "comment"]}
        ]
    }
    
    import json
    with open(vscode_dir / "language-configuration.json", "w") as f:
        json.dump(language_config, f, indent=2)
    
    # Tasks configuration
    tasks_config = {
        "version": "2.0.0",
        "tasks": [
            {
                "label": "Transpile SundaLang",
                "type": "shell",
                "command": "python",
                "args": ["src/sundalang_transpiler.py", "${file}"],
                "group": "build",
                "presentation": {
                    "echo": True,
                    "reveal": "always",
                    "focus": False,
                    "panel": "shared"
                },
                "problemMatcher": []
            }
        ]
    }
    
    with open(vscode_dir / "tasks.json", "w") as f:
        json.dump(tasks_config, f, indent=2)
    
    print("✓ Created VSCode configuration files")

def run_tests():
    """Run basic tests"""
    print("\nRunning basic tests...")
    try:
        subprocess.check_call([sys.executable, "test_transpiler.py", "sample"])
        subprocess.check_call([sys.executable, "test_transpiler.py", "test"])
        print("✓ Tests completed")
        return True
    except subprocess.CalledProcessError as e:
        print(f"✗ Tests failed: {e}")
        return False

def main():
    print("=== SundaLang Setup ===")
    print("Menyiapkan environment untuk bahasa pemrograman SundaLang")
    print()
    
    success = True
    
    # Check system requirements
    if not check_java():
        print("\n⚠️  Java diperlukan untuk menjalankan hasil transpilasi")
        print("   Download dari: https://www.oracle.com/java/technologies/downloads/")
        success = False
    
    if not check_javac():
        print("\n⚠️  Java Development Kit (JDK) diperlukan untuk kompilasi")
        print("   Download JDK dari: https://www.oracle.com/java/technologies/downloads/")
    
    # Setup Python environment
    if not install_requirements():
        success = False
    
    # Setup project structure
    setup_directories()
    create_launcher_script()
    create_vscode_extension_config()
    
    print("\n=== Setup Summary ===")
    if success:
        print("✓ Setup completed successfully!")
        print("\nCara menggunakan SundaLang:")
        print("1. Tulis program dalam file .sunda")
        print("2. Jalankan: python src/sundalang_transpiler.py program.sunda")
        print("   atau: ./sundalang program.sunda (Unix)")
        print("   atau: sundalang.bat program.sunda (Windows)")
        print("3. Compile hasil: javac output.java")
        print("4. Jalankan: java ClassName")
        
        print("\nContoh program tersedia di direktori examples/")
        print("Jalankan test: python test_transpiler.py")
        
        # Run tests if everything is set up
        if check_javac():
            run_tests()
        
    else:
        print("✗ Setup completed with warnings")
        print("Beberapa fitur mungkin tidak berfungsi dengan baik")
    
    print("\nSelamat menggunakan SundaLang! 🎉")
    print("Wilujeng sumping ka SundaLang!")

if __name__ == "__main__":
    main()