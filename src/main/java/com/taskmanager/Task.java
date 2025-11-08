package com.taskmanager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Görev yönetim sistemindeki bir görevi temsil eden model sınıfı.
 */
public class Task {
    private int id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private Priority priority;

    public enum Priority {
        LOW, MEDIUM, HIGH
    }

    public Task(int id, String title, String description, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = false;
        this.createdAt = LocalDateTime.now();
        this.completedAt = null;
    }

    // Getter ve Setter metodları
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
        if (completed && this.completedAt == null) {
            this.completedAt = LocalDateTime.now();
        } else if (!completed) {
            this.completedAt = null;
        }
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    /**
     * Görevin formatlanmış string gösterimini döndürür.
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String status = completed ? "✓ Tamamlandı" : "○ Beklemede";
        String priorityEmoji = getPriorityEmoji(priority);
        String completedInfo = completed && completedAt != null 
            ? " | Tamamlandı: " + completedAt.format(formatter) 
            : "";
        
        return String.format(
            "[%d] %s %s - %s\n   Açıklama: %s\n   Oluşturulma: %s%s",
            id, priorityEmoji, status, title, description, 
            createdAt.format(formatter), completedInfo
        );
    }

    private String getPriorityEmoji(Priority priority) {
        switch (priority) {
            case HIGH:
                return "🔴";
            case MEDIUM:
                return "🟡";
            case LOW:
                return "🟢";
            default:
                return "⚪";
        }
    }

    /**
     * Görevi dosya depolama için CSV formatına dönüştürür.
     */
    public String toCSV() {
        return String.format("%d,%s,%s,%s,%s,%s,%s",
            id,
            escapeCSV(title),
            escapeCSV(description),
            completed,
            priority,
            createdAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
            completedAt != null ? completedAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) : ""
        );
    }

    /**
     * CSV formatından bir görev oluşturur.
     */
    public static Task fromCSV(String csvLine) {
        String[] parts = csvLine.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
        int id = Integer.parseInt(parts[0]);
        String title = unescapeCSV(parts[1]);
        String description = unescapeCSV(parts[2]);
        boolean completed = Boolean.parseBoolean(parts[3]);
        Priority priority = Priority.valueOf(parts[4]);
        LocalDateTime createdAt = LocalDateTime.parse(parts[5]);
        
        Task task = new Task(id, title, description, priority);
        task.setCreatedAt(createdAt);
        if (completed) {
            task.setCompleted(true);
            if (parts.length > 6 && !parts[6].isEmpty()) {
                task.setCompletedAt(LocalDateTime.parse(parts[6]));
            }
        }
        
        return task;
    }

    private static String escapeCSV(String value) {
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    private static String unescapeCSV(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1).replace("\"\"", "\"");
        }
        return value;
    }
}

