public class TestStackOnQueue {
    public static void main(String[] args) {
        // Создаём новый экземпляр стека
        StackOnQueue stack = new StackOnQueue();
        stack.push(10);
        stack.push(20);

        // Проверяем
        System.out.println("Вершина стека (top): " + stack.top());
        System.out.println("Извлечённый элемент (pop): " + stack.pop());
        System.out.println("Стек пуст (empty): " + stack.empty());
        System.out.println("Все элементы стека: " + stack);
    }
}
