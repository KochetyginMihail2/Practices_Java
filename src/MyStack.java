import java.util.ArrayList;

public class MyStack {
    private ArrayList<Object> list;

    // Конструктор
    public MyStack() {
        list = new ArrayList<>();
    }

    // Проверка стека на пустоту
    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Количество элементов в стеке
    public int getSize() {
        return list.size();
    }

    // Возвращает последний элемент стека
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    // Возвращает и удаляет последний элемент стека
    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        return list.remove(list.size() - 1);
    }

    // Добавляет элемент в конец стека
    public void push(Object o) {
        list.add(o);
    }

    // Информация о стеке
    @Override
    public String toString() {
        return "Cтек: " + list.toString();
    }
}