import java.util.List;

public class SVMClassifier {
    private double[] weights; // w1 ve w2 (X ve Y koordinatları için ağırlıklar)
    private double bias;      // b değeri (Doğrunun orijinden sapması)

    // Hiperparametreler (Bunlar algoritmanın ne kadar hassas çalışacağını belirler)
    private double learningRate = 0.001; // Öğrenme hızı (Adım büyüklüğü)
    private double lambdaParam = 0.01;   // Marjini genişletmek için ceza parametresi
    private int epochs = 1000;           // Çizgiyi düzeltme döngüsü sayısı

    public SVMClassifier() {
        weights = new double[2]; // 2 boyutlu düzlem (X, Y)
        bias = 0;
    }

    // Algoritmanın eğitildiği (çizginin bulunduğu) metot
    public void train(List<Point> dataset) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            for (Point p : dataset) {
                // Matematiksel koşul: y_i * (w * x_i + b) >= 1
                // Bu formül, noktanın güvenlik koridorunun (marjinin) dışında ve doğru tarafta olup olmadığını kontrol eder.
                double condition = p.getLabel() * ((weights[0] * p.getX() + weights[1] * p.getY()) + bias);

                if (condition >= 1) {
                    // Nokta güvende. Sadece koridoru (marjini) genişletmek için ağırlıkları hafifçe güncelle.
                    weights[0] -= learningRate * (2 * lambdaParam * weights[0]);
                    weights[1] -= learningRate * (2 * lambdaParam * weights[1]);
                } else {
                    // HATA! Nokta koridorun içinde veya yanlış tarafta. Çizgiyi noktaya göre şiddetle düzelt.
                    weights[0] -= learningRate * (2 * lambdaParam * weights[0] - p.getX() * p.getLabel());
                    weights[1] -= learningRate * (2 * lambdaParam * weights[1] - p.getY() * p.getLabel());
                    bias -= learningRate * (-p.getLabel());
                }
            }
        }
    }

    // Sunum ve Demo için denklemi metin olarak veren metot
    public String getHyperplaneEquation() {
        return String.format("%.4f * X + %.4f * Y + %.4f = 0", weights[0], weights[1], bias);
    }
}