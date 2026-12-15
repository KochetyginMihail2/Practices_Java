public class TestPrototype {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация Circle ===");
        Circle originalCircle = new Circle(5.0);
        System.out.println("Оригинал до клонирования: " + originalCircle);

        // Клонируем
        Circle clonedCircle = (Circle) originalCircle.clone();
        clonedCircle.setRadius(12.0);

        System.out.println("Оригинал после изменения копии: " + originalCircle);
        System.out.println("Копия после изменения:          " + clonedCircle);

        System.out.println("\n=== Демонстрация Rectangle ===");
        Rectangle originalRect = new Rectangle(10.0, 4.0);
        System.out.println("Оригинал до клонирования: " + originalRect);

        // Клонируем
        Rectangle clonedRect = (Rectangle) originalRect.clone();
        clonedRect.setWidth(25.0);
        clonedRect.setHeight(8.5);

        System.out.println("Оригинал после изменения копии: " + originalRect);
        System.out.println("Копия после изменения:          " + clonedRect);
    }
}