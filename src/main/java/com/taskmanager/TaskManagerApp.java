package com.taskmanager;

import java.util.*;

/**
 * Görev Yönetim Sistemi için ana uygulama sınıfı.
 * Konsol tabanlı kullanıcı arayüzü sağlar.
 */
public class TaskManagerApp {
    private TaskManager taskManager;
    private Scanner scanner;

    public TaskManagerApp() {
        this.taskManager = new TaskManager();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Uygulamanın ana giriş noktası.
     */
    public static void main(String[] args) {
        TaskManagerApp app = new TaskManagerApp();
        app.run();
    }

    /**
     * Ana uygulama döngüsünü çalıştırır.
     */
    public void run() {
        // Dosyadan görevleri yükle
        List<Task> savedTasks = FileManager.loadTasks();
        if (!savedTasks.isEmpty()) {
            taskManager.loadTasks(savedTasks);
            System.out.println("✓ " + savedTasks.size() + " görev yüklendi.\n");
        }

        printWelcomeMessage();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    completeTask();
                    break;
                case 4:
                    updateTask();
                    break;
                case 5:
                    deleteTask();
                    break;
                case 6:
                    searchTasks();
                    break;
                case 7:
                    viewStatistics();
                    break;
                case 8:
                    viewTasksByPriority();
                    break;
                case 9:
                    viewTasksByStatus();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("❌ Geçersiz seçim! Lütfen tekrar deneyin.");
            }
            
            if (running) {
                System.out.println("\n" + "─".repeat(50) + "\n");
            }
        }

        // Çıkıştan önce görevleri kaydet
        saveTasks();
        System.out.println("\n👋 Görevler kaydedildi. İyi günler!");
        scanner.close();
    }

    /**
     * Karşılama mesajını yazdırır.
     */
    private void printWelcomeMessage() {
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║        📋 GÖREV YÖNETİM SİSTEMİ                      ║");
        System.out.println("║        Task Management System v1.0                   ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Ana menüyü yazdırır.
     */
    private void printMenu() {
        System.out.println("┌─────────────────────────────────────────────────────┐");
        System.out.println("│  MENÜ                                               │");
        System.out.println("├─────────────────────────────────────────────────────┤");
        System.out.println("│  1. Yeni Görev Ekle                                │");
        System.out.println("│  2. Tüm Görevleri Görüntüle                        │");
        System.out.println("│  3. Görevi Tamamla                                 │");
        System.out.println("│  4. Görevi Güncelle                                │");
        System.out.println("│  5. Görevi Sil                                     │");
        System.out.println("│  6. Görev Ara                                      │");
        System.out.println("│  7. İstatistikleri Görüntüle                       │");
        System.out.println("│  8. Önceliğe Göre Görevleri Görüntüle              │");
        System.out.println("│  9. Duruma Göre Görevleri Görüntüle                │");
        System.out.println("│  0. Çıkış                                          │");
        System.out.println("└─────────────────────────────────────────────────────┘");
        System.out.print("Seçiminiz: ");
    }

    /**
     * Kullanıcının girdisinden seçimi alır.
     */
    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Yeni bir görev ekler.
     */
    private void addTask() {
        System.out.println("\n┌─ Yeni Görev Ekle ─────────────────────────────────┐");
        System.out.print("Başlık: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("❌ Başlık boş olamaz!");
            return;
        }

        System.out.print("Açıklama: ");
        String description = scanner.nextLine().trim();

        System.out.println("Öncelik seviyesi:");
        System.out.println("  1. Düşük (LOW)");
        System.out.println("  2. Orta (MEDIUM)");
        System.out.println("  3. Yüksek (HIGH)");
        System.out.print("Seçiminiz (1-3, varsayılan: 2): ");
        
        Task.Priority priority = Task.Priority.MEDIUM;
        String priorityChoice = scanner.nextLine().trim();
        switch (priorityChoice) {
            case "1":
                priority = Task.Priority.LOW;
                break;
            case "3":
                priority = Task.Priority.HIGH;
                break;
            default:
                priority = Task.Priority.MEDIUM;
        }

        Task task = taskManager.addTask(title, description, priority);
        System.out.println("\n✓ Görev başarıyla eklendi!");
        System.out.println(task);
        saveTasks();
    }

    /**
     * Tüm görevleri görüntüler.
     */
    private void viewTasks() {
        List<Task> tasks = taskManager.getSortedTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("\n📭 Henüz görev yok.");
            return;
        }

        System.out.println("\n┌─ Tüm Görevler ────────────────────────────────────┐");
        for (Task task : tasks) {
            System.out.println(task);
            System.out.println();
        }
        System.out.println("└─────────────────────────────────────────────────────┘");
    }

    /**
     * Bir görevi tamamlar.
     */
    private void completeTask() {
        System.out.print("\nTamamlanacak görev ID'si: ");
        int id = getChoice();
        
        if (taskManager.completeTask(id)) {
            System.out.println("✓ Görev tamamlandı olarak işaretlendi!");
            saveTasks();
        } else {
            System.out.println("❌ Görev bulunamadı veya zaten tamamlanmış!");
        }
    }

    /**
     * Bir görevi günceller.
     */
    private void updateTask() {
        System.out.print("\nGüncellenecek görev ID'si: ");
        int id = getChoice();
        
        Task task = taskManager.getTaskById(id);
        if (task == null) {
            System.out.println("❌ Görev bulunamadı!");
            return;
        }

        System.out.println("Mevcut görev:");
        System.out.println(task);
        System.out.println("\nYeni bilgileri girin (boş bırakmak için Enter'a basın):");

        System.out.print("Yeni başlık: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            title = task.getTitle();
        }

        System.out.print("Yeni açıklama: ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty()) {
            description = task.getDescription();
        }

        System.out.println("Yeni öncelik (1: LOW, 2: MEDIUM, 3: HIGH): ");
        String priorityChoice = scanner.nextLine().trim();
        Task.Priority priority = task.getPriority();
        if (!priorityChoice.isEmpty()) {
            switch (priorityChoice) {
                case "1":
                    priority = Task.Priority.LOW;
                    break;
                case "3":
                    priority = Task.Priority.HIGH;
                    break;
                default:
                    priority = Task.Priority.MEDIUM;
            }
        }

        if (taskManager.updateTask(id, title, description, priority)) {
            System.out.println("✓ Görev başarıyla güncellendi!");
            saveTasks();
        } else {
            System.out.println("❌ Görev güncellenemedi!");
        }
    }

    /**
     * Bir görevi siler.
     */
    private void deleteTask() {
        System.out.print("\nSilinecek görev ID'si: ");
        int id = getChoice();
        
        Task task = taskManager.getTaskById(id);
        if (task == null) {
            System.out.println("❌ Görev bulunamadı!");
            return;
        }

        System.out.println("Silinecek görev:");
        System.out.println(task);
        System.out.print("\nEmin misiniz? (e/h): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("e") || confirm.equals("evet")) {
            if (taskManager.removeTask(id)) {
                System.out.println("✓ Görev silindi!");
                saveTasks();
            } else {
                System.out.println("❌ Görev silinemedi!");
            }
        } else {
            System.out.println("İşlem iptal edildi.");
        }
    }

    /**
     * Görevleri arar.
     */
    private void searchTasks() {
        System.out.print("\nArama terimi: ");
        String query = scanner.nextLine().trim();
        
        if (query.isEmpty()) {
            System.out.println("❌ Arama terimi boş olamaz!");
            return;
        }

        List<Task> results = taskManager.searchTasks(query);
        
        if (results.isEmpty()) {
            System.out.println("📭 Arama sonucu bulunamadı.");
            return;
        }

        System.out.println("\n┌─ Arama Sonuçları (" + results.size() + " görev) ─────────┐");
        for (Task task : results) {
            System.out.println(task);
            System.out.println();
        }
        System.out.println("└─────────────────────────────────────────────────────┘");
    }

    /**
     * İstatistikleri görüntüler.
     */
    private void viewStatistics() {
        Map<String, Integer> stats = taskManager.getStatistics();
        
        System.out.println("\n┌─ İstatistikler ───────────────────────────────────┐");
        System.out.println("│  Toplam Görev:        " + String.format("%3d", stats.get("total")) + "                  │");
        System.out.println("│  Tamamlanan:          " + String.format("%3d", stats.get("completed")) + "                  │");
        System.out.println("│  Bekleyen:            " + String.format("%3d", stats.get("pending")) + "                  │");
        System.out.println("│  Yüksek Öncelikli:    " + String.format("%3d", stats.get("high_priority")) + "                  │");
        System.out.println("└─────────────────────────────────────────────────────┘");
        
        if (stats.get("total") > 0) {
            double completionRate = (double) stats.get("completed") / stats.get("total") * 100;
            System.out.printf("Tamamlanma Oranı: %.1f%%\n", completionRate);
        }
    }

    /**
     * Önceliğe göre görevleri görüntüler.
     */
    private void viewTasksByPriority() {
        System.out.println("Öncelik seviyesi:");
        System.out.println("  1. Düşük (LOW)");
        System.out.println("  2. Orta (MEDIUM)");
        System.out.println("  3. Yüksek (HIGH)");
        System.out.print("Seçiminiz: ");
        
        String choice = scanner.nextLine().trim();
        Task.Priority priority;
        
        switch (choice) {
            case "1":
                priority = Task.Priority.LOW;
                break;
            case "3":
                priority = Task.Priority.HIGH;
                break;
            default:
                priority = Task.Priority.MEDIUM;
        }

        List<Task> tasks = taskManager.getTasksByPriority(priority);
        
        if (tasks.isEmpty()) {
            System.out.println("\n📭 Bu öncelik seviyesinde görev yok.");
            return;
        }

        System.out.println("\n┌─ " + priority + " Öncelikli Görevler ─────────────────────┐");
        for (Task task : tasks) {
            System.out.println(task);
            System.out.println();
        }
        System.out.println("└─────────────────────────────────────────────────────┘");
    }

    /**
     * Duruma göre görevleri görüntüler.
     */
    private void viewTasksByStatus() {
        System.out.println("Durum:");
        System.out.println("  1. Tamamlanan");
        System.out.println("  2. Bekleyen");
        System.out.print("Seçiminiz: ");
        
        String choice = scanner.nextLine().trim();
        boolean completed = choice.equals("1");
        
        List<Task> tasks = taskManager.getTasksByStatus(completed);
        
        if (tasks.isEmpty()) {
            String status = completed ? "tamamlanmış" : "bekleyen";
            System.out.println("\n📭 " + status + " görev yok.");
            return;
        }

        String statusText = completed ? "Tamamlanan" : "Bekleyen";
        System.out.println("\n┌─ " + statusText + " Görevler ──────────────────────────────┐");
        for (Task task : tasks) {
            System.out.println(task);
            System.out.println();
        }
        System.out.println("└─────────────────────────────────────────────────────┘");
    }

    /**
     * Görevleri dosyaya kaydeder.
     */
    private void saveTasks() {
        FileManager.saveTasks(taskManager.getAllTasks());
    }
}

