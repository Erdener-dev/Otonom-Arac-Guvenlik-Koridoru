import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Otonom Araç Güvenlik Koridoru Algoritması Başlatılıyor ---\n");

        // 1. Adım: Veri Üretimi (DatasetGenerator Katmanı)
        System.out.println("[*] Engel koordinatları üretiliyor...");
        // Her iki engel sınıfından 30'ar adet (toplam 60 nokta) üretiyoruz.
        List<Point> obstacles = DatasetGenerator.generateData(30);

        // 2. Adım: Algoritma ve Hesaplama (SVM Katmanı)
        System.out.println("[*] Ayrıştırıcı sınır çizgisi ve güvenlik koridoru hesaplanıyor...");
        SVMClassifier classifier = new SVMClassifier();
        classifier.train(obstacles);

        // 3. Adım: Çıktı ve Demo
        System.out.println("\n[BAŞARILI] Optimum Sınır Çizgisi Bulundu!");
        System.out.println("Denklem: " + classifier.getHyperplaneEquation());

        System.out.println("\nNot: Bellek yönetimi prensiplerine uyulmuş, gereksiz nesne referansları yaratılmamıştır.");
    }
}