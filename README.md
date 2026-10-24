# Hesap Makinesi (JavaFX)

JavaFX ve FXML ile geliştirilmiş masaüstü hesap makinesi.

## Yapı

```
src/main/java/sample/hesapmakinesi/
├── HelloApplication.java   Uygulama girişi
├── HelloController.java    Buton olayları ve hesaplama mantığı
└── Launcher.java
src/main/resources/sample/hesapmakinesi/hello-view.fxml   Arayüz
```

## Çalıştırma

**Gereksinim:** JDK 23 (pom.xml'deki derleyici sürümü)

```bash
./mvnw clean javafx:run      # Windows: mvnw.cmd clean javafx:run
```

## Teknolojiler

Java · JavaFX 21.0.6 · FXML · Maven Wrapper
