public class Circle implements Shape {
    private double radius;

    // Конструктор
    public Circle(double radius) {
        this.radius = radius;
    }

    // Геттер
    public double getRadius() { return radius; }

    // Сеттер
    public void setRadius(double radius) { this.radius = radius; }

    // Клонирование круга
    @Override
    public Shape clone() {
        try {
            return (Circle) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    // Строковое представление
    @Override
    public String toString() {
        return "Circle{radius=" + radius + "}";
    }
}