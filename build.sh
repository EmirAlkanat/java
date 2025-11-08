#!/bin/bash

# Task Management System - Build Script

echo "🔨 Görev Yönetim Sistemi - Derleme başlatılıyor..."

# Create output directory
mkdir -p out

# Compile Java files
echo "📦 Java sınıfları derleniyor..."
javac -d out -encoding UTF-8 src/main/java/com/taskmanager/*.java

if [ $? -eq 0 ]; then
    echo "✅ Derleme başarılı!"
    echo ""
    echo "🚀 Uygulamayı çalıştırmak için:"
    echo "   java -cp out com.taskmanager.TaskManagerApp"
    echo ""
    read -p "Uygulamayı şimdi çalıştırmak ister misiniz? (e/h): " answer
    if [ "$answer" = "e" ] || [ "$answer" = "E" ]; then
        echo ""
        java -cp out com.taskmanager.TaskManagerApp
    fi
else
    echo "❌ Derleme başarısız!"
    exit 1
fi

