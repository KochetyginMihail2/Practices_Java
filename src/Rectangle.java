public class Rectangle implements Shape {
    private double width;
    private double height;

    // Конструктор
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Геттеры
    public double getWidth() { return width; }
    public double getHeight() { return height; }

    // Сеттеры
    public void setWidth(double width) { this.width = width; }
    public void setHeight(double height) { this.height = height; }

    // Клонирование прямоугольника
    @Override
    public Shape clone() {
        try {
            return (Rectangle) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    // Строковое представление
    @Override
    public String toString() {
        return "Rectangle{width=" + width + ", height=" + height + "}";
    }
}