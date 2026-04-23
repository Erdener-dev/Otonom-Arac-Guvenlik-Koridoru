public class Point {
    private double x;
    private double y;
    private int label; // +1 birinci engel sınıfı için, -1 ikinci engel sınıfı için

    // Constructor (Yapıcı Metot)
    public Point(double x, double y, int label) {
        this.x = x;
        this.y = y;
        this.label = label;
    }

    // Getter Metotları
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getLabel() {
        return label;
    }

    // Konsolda test ederken veriyi düzgün okuyabilmek için
    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                ", label=" + label +
                '}';
    }
}