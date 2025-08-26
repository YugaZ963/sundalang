@echo off
REM Script untuk menjalankan program SundaLang
REM Penggunaan: jalankan_sundalang.bat nama_file.sunda

if "%1"=="" (
    echo Penggunaan: jalankan_sundalang.bat nama_file.sunda
    echo Contoh: jalankan_sundalang.bat contoh_sederhana.sunda
    exit /b 1
)

set SUNDA_FILE=%1
set BASE_NAME=%~n1

REM Transpilasi dan setup
python src/sundalang_transpiler.py "%SUNDA_FILE%" >nul 2>&1
if errorlevel 1 (
    echo ERROR: Transpilasi gagal!
    exit /b 1
)

REM Setup variabel
set JAVA_FILE=%BASE_NAME%.java
set PACKAGE_NAME=belajar.sunda
for /f "usebackq delims=" %%i in (`powershell -Command "$parts = '%BASE_NAME%' -split '_'; ($parts | ForEach-Object { $_.Substring(0,1).ToUpper() + $_.Substring(1).ToLower() }) -join ''"`) do set CLASS_NAME=%%i

REM Buat direktori dan kompilasi
if not exist "belajar" mkdir "belajar" >nul 2>&1
if not exist "belajar\sunda" mkdir "belajar\sunda" >nul 2>&1
ren "%JAVA_FILE%" "%CLASS_NAME%.java" >nul 2>&1
if exist "belajar\sunda\%CLASS_NAME%.java" del "belajar\sunda\%CLASS_NAME%.java" >nul 2>&1
move "%CLASS_NAME%.java" "belajar\sunda\%CLASS_NAME%.java" >nul 2>&1
javac "belajar\sunda\%CLASS_NAME%.java"
if errorlevel 1 (
    echo ERROR: Kompilasi gagal!
    exit /b 1
)

REM Jalankan program
java -cp . %PACKAGE_NAME%.%CLASS_NAME%