# 📋 Task Management System (Görev Yönetim Sistemi)

Modern, konsol tabanlı bir Java görev yönetim uygulaması. Görevlerinizi ekleyin, yönetin ve takip edin!

## 🌟 Özellikler

- ✅ Görev ekleme, güncelleme ve silme
- ✅ Görevleri tamamlama/geri alma
- ✅ Öncelik seviyeleri (Düşük, Orta, Yüksek)
- ✅ Görev arama özelliği
- ✅ İstatistikler ve raporlar
- ✅ Öncelik ve duruma göre filtreleme
- ✅ Otomatik dosya kaydetme/yükleme (CSV formatı)
- ✅ Kullanıcı dostu konsol arayüzü
- ✅ Türkçe arayüz

## 📁 Proje Yapısı

```
java/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── taskmanager/
│       │           ├── Task.java           # Görev model sınıfı
│       │           ├── TaskManager.java    # Görev yönetim servisi
│       │           ├── FileManager.java    # Dosya işlemleri
│       │           └── TaskManagerApp.java # Ana uygulama
│       └── resources/
├── data/
│   └── tasks.csv                          # Görev verileri (otomatik oluşturulur)
├── README.md
└── .gitignore
```

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler

- Java JDK 8 veya üzeri
- Terminal/Command Prompt

### Adımlar

1. **Projeyi klonlayın veya indirin**
   ```bash
   git clone <repository-url>
   cd java
   ```

2. **Java sınıflarını derleyin**
   ```bash
   javac -d out src/main/java/com/taskmanager/*.java
   ```

3. **Uygulamayı çalıştırın**
   ```bash
   java -cp out com.taskmanager.TaskManagerApp
   ```

   Veya Windows'ta:
   ```bash
   java -cp out com.taskmanager.TaskManagerApp
   ```

### Hızlı Başlangıç (Linux/Mac)

```bash
# Derleme ve çalıştırma
javac -d out src/main/java/com/taskmanager/*.java && java -cp out com.taskmanager.TaskManagerApp
```

## 💻 Kullanım

Uygulama başlatıldığında bir menü görüntülenecektir:

```
┌─────────────────────────────────────────────────────┐
│  MENÜ                                               │
├─────────────────────────────────────────────────────┤
│  1. Yeni Görev Ekle                                │
│  2. Tüm Görevleri Görüntüle                        │
│  3. Görevi Tamamla                                 │
│  4. Görevi Güncelle                                │
│  5. Görevi Sil                                     │
│  6. Görev Ara                                      │
│  7. İstatistikleri Görüntüle                       │
│  8. Önceliğe Göre Görevleri Görüntüle              │
│  9. Duruma Göre Görevleri Görüntüle                │
│  0. Çıkış                                          │
└─────────────────────────────────────────────────────┘
```

### Örnek Kullanım

1. **Yeni görev ekleme**: Menüden `1` seçeneğini seçin, başlık, açıklama ve öncelik seviyesini girin.

2. **Görevleri görüntüleme**: Menüden `2` seçeneğini seçin, tüm görevler öncelik sırasına göre listelenecektir.

3. **Görev tamamlama**: Menüden `3` seçeneğini seçin ve tamamlanacak görevin ID'sini girin.

4. **Görev arama**: Menüden `6` seçeneğini seçin ve arama terimini girin.

## 📊 Veri Depolama

Görevler `data/tasks.csv` dosyasında CSV formatında saklanır. Uygulama her değişiklikte otomatik olarak kaydeder ve başlangıçta otomatik yükler.

### CSV Formatı

```csv
id,title,description,completed,priority,createdAt,completedAt
1,"Örnek Görev","Bu bir örnek görevdir",false,HIGH,2024-01-15T10:30:00,
```

## 🏗️ Mimari

### Task (Model)
- Görev verilerini temsil eder
- Öncelik seviyelerini yönetir
- CSV formatına dönüştürme/dönüşüm işlemleri

### TaskManager (Service)
- Görev iş mantığını yönetir
- Görev ekleme, silme, güncelleme
- Filtreleme ve arama işlemleri
- İstatistik hesaplama

### FileManager (Utility)
- Dosya okuma/yazma işlemleri
- CSV formatında veri yönetimi
- Veri dizini yönetimi

### TaskManagerApp (Main)
- Kullanıcı arayüzü
- Menü yönetimi
- Kullanıcı girdilerini işleme

## 🔧 Özelleştirme

### Öncelik Seviyeleri

Öncelik seviyeleri `Task.Priority` enum'unda tanımlanmıştır:
- `LOW` (Düşük) - 🟢
- `MEDIUM` (Orta) - 🟡
- `HIGH` (Yüksek) - 🔴

### Veri Dosyası Konumu

Varsayılan veri dosyası konumu `data/tasks.csv`'dir. `FileManager.java` dosyasında değiştirilebilir.

## 📝 Lisans

Bu proje açık kaynaklıdır ve serbestçe kullanılabilir.

## 👨‍💻 Geliştirici

Java ile geliştirilmiş modern görev yönetim sistemi.

## 🤝 Katkıda Bulunma

1. Fork edin
2. Feature branch oluşturun (`git checkout -b feature/AmazingFeature`)
3. Değişikliklerinizi commit edin (`git commit -m 'Add some AmazingFeature'`)
4. Branch'inizi push edin (`git push origin feature/AmazingFeature`)
5. Pull Request oluşturun

## 📞 İletişim

Sorularınız veya önerileriniz için issue açabilirsiniz.

---

⭐ Bu projeyi beğendiyseniz yıldız vermeyi unutmayın!

# java
# java
