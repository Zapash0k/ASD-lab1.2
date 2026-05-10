import java.util.Random;

public class Trapezoid {

    private Point A;
    private Point B;
    private Point C;
    private Point D;

    public Trapezoid() {

        Random random = new Random();

        // Генерація координат
        double x1 = random.nextInt(10);
        double y1 = random.nextInt(10);

        double x2 = x1 + 2 + random.nextInt(5);
        double y2 = y1;

        double x3 = x2 - 1;
        double y3 = y2 + 3 + random.nextInt(5);

        double x4 = x1 + 1;
        double y4 = y3;

        A = new Point(x1, y1);
        B = new Point(x2, y2);
        C = new Point(x3, y3);
        D = new Point(x4, y4);
    }

    // Довжина між двома точками
    private double distance(Point p1, Point p2) {
        return Math.sqrt(
                Math.pow(p2.x - p1.x, 2) +
                        Math.pow(p2.y - p1.y, 2)
        );
    }

    // Периметр
    public double getPerimeter() {

        return distance(A, B)
                + distance(B, C)
                + distance(C, D)
                + distance(D, A);
    }

    // Площа
    public double getArea() {

        double base1 = distance(A, B);
        double base2 = distance(C, D);

        double height = Math.abs(C.y - B.y);

        return ((base1 + base2) * height) / 2.0;
    }

    // Ключ
    public int getKey() {
        return (int) getPerimeter();
    }

    @Override
    public String toString() {

        return String.format(
                "Trapezoid { P=%.2f, S=%.2f }",
                getPerimeter(),
                getArea()
        );
    }
}