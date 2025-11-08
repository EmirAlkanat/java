package com.taskmanager;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Dosya işlemlerini (görevleri kaydetme/yükleme) yöneten FileManager yardımcı sınıfı.
 */
public class FileManager {
    private static final String DATA_DIR = "data";
    private static final String DATA_FILE = "tasks.csv";

    /**
     * Veri dosyasının yolunu alır.
     */
    private static Path getDataFilePath() {
        Path dataDir = Paths.get(DATA_DIR);
        if (!Files.exists(dataDir)) {
            try {
                Files.createDirectories(dataDir);
            } catch (IOException e) {
                System.err.println("Veri klasörü oluşturulamadı: " + e.getMessage());
            }
        }
        return dataDir.resolve(DATA_FILE);
    }

    /**
     * Görevleri bir CSV dosyasına kaydeder.
     */
    public static boolean saveTasks(List<Task> tasks) {
        Path filePath = getDataFilePath();
        
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            // Başlık satırını yaz
            writer.write("id,title,description,completed,priority,createdAt,completedAt");
            writer.newLine();
            
            // Görevleri yaz
            for (Task task : tasks) {
                writer.write(task.toCSV());
                writer.newLine();
            }
            
            return true;
        } catch (IOException e) {
            System.err.println("Görevler kaydedilemedi: " + e.getMessage());
            return false;
        }
    }

    /**
     * Bir CSV dosyasından görevleri yükler.
     */
    public static List<Task> loadTasks() {
        Path filePath = getDataFilePath();
        List<Task> tasks = new ArrayList<>();
        
        if (!Files.exists(filePath)) {
            return tasks;
        }
        
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            // Başlık satırını atla
            String line = reader.readLine();
            if (line == null || !line.startsWith("id")) {
                return tasks;
            }
            
            // Görevleri oku
            while ((line = reader.readLine()) != null) {
                try {
                    if (!line.trim().isEmpty()) {
                        Task task = Task.fromCSV(line);
                        tasks.add(task);
                    }
                } catch (Exception e) {
                    System.err.println("Satır okunamadı: " + line + " - Hata: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Görevler yüklenemedi: " + e.getMessage());
        }
        
        return tasks;
    }

    /**
     * Veri dosyasının var olup olmadığını kontrol eder.
     */
    public static boolean dataFileExists() {
        return Files.exists(getDataFilePath());
    }

    /**
     * Veri dosyasını siler.
     */
    public static boolean deleteDataFile() {
        try {
            return Files.deleteIfExists(getDataFilePath());
        } catch (IOException e) {
            System.err.println("Dosya silinemedi: " + e.getMessage());
            return false;
        }
    }
}

