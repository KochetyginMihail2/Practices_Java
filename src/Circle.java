public class Circle implements Comparable<Circle> {
    private final double radius;

    // Конструктор
    public Circle(double radius) {
        this.radius = radius;
    }

    // Геттер
    public double getRadius() {
        return radius;
    }

    // Переопределение сравнения
    @Override
    public int compareTo(Circle other) {
        return Double.compare(this.radius, other.radius);
    }

    // Вывод информации
    @Override
    public String toString() {
        return "Circle(radius=" + radius + ")";
    }
}