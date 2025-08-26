@echo off
REM SundaLang Transpiler Launcher
REM Usage: sundalang input.sunda [output.java]

set SCRIPT_DIR=%~dp0
python "%SCRIPT_DIR%src\sundalang_transpiler.py" %*
