@echo off
REM Task Management System - Build Script for Windows

echo 🔨 Görev Yönetim Sistemi - Derleme başlatılıyor...

REM Create output directory
if not exist out mkdir out

REM Compile Java files
echo 📦 Java sınıfları derleniyor...
javac -d out -encoding UTF-8 src\main\java\com\taskmanager\*.java

if %errorlevel% equ 0 (
    echo ✅ Derleme başarılı!
    echo.
    echo 🚀 Uygulamayı çalıştırmak için:
    echo    java -cp out com.taskmanager.TaskManagerApp
    echo.
    set /p answer="Uygulamayı şimdi çalıştırmak ister misiniz? (e/h): "
    if /i "%answer%"=="e" (
        echo.
        java -cp out com.taskmanager.TaskManagerApp
    )
) else (
    echo ❌ Derleme başarısız!
    exit /b 1
)

