# Otonom Araç Navigasyon Sistemi: Maksimum Marjinli Sınıflandırıcı (SVM)

Bu proje, otonom bir aracın navigasyon sistemi için iki farklı engel sınıfı arasında "en geniş güvenlik koridorunu" oluşturacak matematiksel modelin ve algoritmanın Java kullanılarak sıfırdan geliştirilmiş halidir. Proje, Makine Öğrenmesi literatüründeki **Destek Vektör Makineleri (Support Vector Machine - SVM)** mantığına dayanmaktadır.

## 🚀 Projenin Amacı ve Özellikleri

2 boyutlu bir düzlemde birbirinden doğrusal olarak ayrılabilen iki engel grubunu ayıran sadece *herhangi* bir çizgi değil; her iki sınıftaki en yakın engellere olan uzaklığın **maksimum** olduğu optimum karar sınırını (hiperdüzlemi) bulmak hedeflenmiştir.

* **Sıfırdan Algoritma Tasarımı:** Hiçbir dış kütüphane kullanılmadan Gradient Descent (Gradyan İnişi) algoritması implemente edilmiştir.
* **OOP Prensipleri:** Katmanlı mimari kullanılarak veri üretimi ve matematiksel hesaplama katmanları birbirinden tamamen izole edilmiştir.
* **Bellek Yönetimi:** Kod güvenliği ve sıfır bellek sızıntısı (zero memory leak) prensiplerine uyulmuş, Java Garbage Collector'a yük bindirmeyen bir mimari kurgulanmıştır.
* **Yüksek Performans:** Algoritma $O(N)$ (Doğrusal Zaman - Linear Time) zaman karmaşıklığı ile çalışarak, gerçek zamanlı sistemler için uygun bir performans sunar.

## 🧮 Matematiksel Model

Algoritma, iki engel sınıfını ayırmak için aşağıdaki doğru denklemini kullanır:
$w_1x + w_2y + b = 0$

Sınır çizgisini optimize etmek için her iterasyonda noktaların konumu şu eşitsizlikle test edilir:
$y_i (w \cdot x_i + b) \geq 1$

Güvenlik koridorunu ihlal eden noktalarda, algoritma ağırlıkları güncelleyerek (Hinge Loss türevi üzerinden) çizgiyi optimum konuma çeker.

## 📂 Proje Mimarisi (Katmanlar)

Proje, S-O-L-I-D ve genel OOP prensiplerine uygun olarak 4 temel sınıftan oluşmaktadır:

1.  **`Point.java`**: Engel koordinatlarını (X, Y) ve etiket bilgisini Kapsülleme (Encapsulation) ile tutan temel veri modeli.
2.  **`DatasetGenerator.java`**: Çekirdek algoritmadan bağımsız olarak, sistemi test etmek için rastgele ancak doğrusal olarak ayrılabilir engel setleri üreten katman.
3.  **`SVMClassifier.java`**: Matematiksel modelin ve Gradyan İnişi optimizasyonunun koşturulduğu, projenin kalbi olan sınıf.
4.  **`Main.java`**: Katmanların bir araya getirildiği ve sonuçların konsola yazdırıldığı ana yürütücü.

## 💻 Kurulum ve Çalıştırma

Projeyi yerel bilgisayarınızda çalıştırmak için:

1. Depoyu klonlayın:
   ```bash
   git clone [https://github.com/KULLANICI_ADIN/SENIN_REPO_ISMIN.git](https://github.com/KULLANICI_ADIN/SENIN_REPO_ISMIN.git)
