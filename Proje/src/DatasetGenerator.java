import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DatasetGenerator {

    /**
     * İki farklı bölgede doğrusal olarak ayrılabilir noktalar üretir.
     * @param countPerClass Her bir engel sınıfından kaçar adet nokta üretileceği
     * @return Üretilen tüm noktaların listesi
     */
    public static List<Point> generateData(int countPerClass) {
        List<Point> points = new ArrayList<>();
        Random random = new Random();

        // 1. Grup (+1 Etiketli Engeller): Genelde sol-üst bölge (X: 1-5, Y: 6-10)
        for (int i = 0; i < countPerClass; i++) {
            double x = 1 + (4 * random.nextDouble());
            double y = 6 + (4 * random.nextDouble());
            points.add(new Point(x, y, 1));
        }

        // 2. Grup (-1 Etiketli Engeller): Genelde sağ-alt bölge (X: 6-10, Y: 1-5)
        for (int i = 0; i < countPerClass; i++) {
            double x = 6 + (4 * random.nextDouble());
            double y = 1 + (4 * random.nextDouble());
            points.add(new Point(x, y, -1));
        }

        return points;
    }
}