package com.taskmanager;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Görevleri yöneten ve iş mantığı sağlayan TaskManager servis sınıfı.
 */
public class TaskManager {
    private List<Task> tasks;
    private int nextId;

    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    /**
     * Bir listeden görevleri yükler (genellikle dosyadan).
     */
    public void loadTasks(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);
        if (!tasks.isEmpty()) {
            this.nextId = tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
        }
    }

    /**
     * Yöneticiye yeni bir görev ekler.
     */
    public Task addTask(String title, String description, Task.Priority priority) {
        Task task = new Task(nextId++, title, description, priority);
        tasks.add(task);
        return task;
    }

    /**
     * ID'ye göre bir görevi siler.
     */
    public boolean removeTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    /**
     * Bir görevi tamamlandı olarak işaretler.
     */
    public boolean completeTask(int id) {
        Task task = getTaskById(id);
        if (task != null && !task.isCompleted()) {
            task.setCompleted(true);
            return true;
        }
        return false;
    }

    /**
     * Bir görevi tamamlanmamış olarak işaretler.
     */
    public boolean uncompleteTask(int id) {
        Task task = getTaskById(id);
        if (task != null && task.isCompleted()) {
            task.setCompleted(false);
            return true;
        }
        return false;
    }

    /**
     * Bir görevin detaylarını günceller.
     */
    public boolean updateTask(int id, String title, String description, Task.Priority priority) {
        Task task = getTaskById(id);
        if (task != null) {
            task.setTitle(title);
            task.setDescription(description);
            task.setPriority(priority);
            return true;
        }
        return false;
    }

    /**
     * ID'ye göre bir görev alır.
     */
    public Task getTaskById(int id) {
        return tasks.stream()
            .filter(task -> task.getId() == id)
            .findFirst()
            .orElse(null);
    }

    /**
     * Tüm görevleri alır.
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    /**
     * Tamamlanma durumuna göre filtrelenmiş görevleri alır.
     */
    public List<Task> getTasksByStatus(boolean completed) {
        return tasks.stream()
            .filter(task -> task.isCompleted() == completed)
            .collect(Collectors.toList());
    }

    /**
     * Önceliğe göre filtrelenmiş görevleri alır.
     */
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream()
            .filter(task -> task.getPriority() == priority)
            .collect(Collectors.toList());
    }

    /**
     * Görev sayısı istatistiklerini alır.
     */
    public Map<String, Integer> getStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", tasks.size());
        stats.put("completed", (int) tasks.stream().filter(Task::isCompleted).count());
        stats.put("pending", (int) tasks.stream().filter(task -> !task.isCompleted()).count());
        stats.put("high_priority", (int) tasks.stream()
            .filter(task -> task.getPriority() == Task.Priority.HIGH && !task.isCompleted())
            .count());
        return stats;
    }

    /**
     * Başlık veya açıklamaya göre görevleri arar.
     */
    public List<Task> searchTasks(String query) {
        String lowerQuery = query.toLowerCase();
        return tasks.stream()
            .filter(task -> task.getTitle().toLowerCase().contains(lowerQuery) ||
                          task.getDescription().toLowerCase().contains(lowerQuery))
            .collect(Collectors.toList());
    }

    /**
     * Görevleri önceliğe göre (HIGH -> MEDIUM -> LOW) ve sonra oluşturulma tarihine göre sıralar.
     */
    public List<Task> getSortedTasks() {
        return tasks.stream()
            .sorted(Comparator
                .comparing((Task t) -> !t.isCompleted()) // Tamamlanmamış görevler önce
                .thenComparing(t -> {
                    switch (t.getPriority()) {
                        case HIGH: return 1;
                        case MEDIUM: return 2;
                        case LOW: return 3;
                        default: return 4;
                    }
                })
                .thenComparing(Task::getCreatedAt))
            .collect(Collectors.toList());
    }
}

