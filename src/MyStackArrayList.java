import java.util.ArrayList;

public class MyStackArrayList extends ArrayList<Object> {

    // Конструктор
    public MyStackArrayList() {
        super();
    }

    // Проверка стека на пустоту
    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    // Количество элементов в стеке
    public int getSize() {
        return size();
    }

    // Возвращает последний элемент стека
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return get(size() - 1);
    }

    // Возвращает и удаляет последний элемент стека
    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        return remove(size() - 1);
    }

    // Добавляет элемент в конец стека
    public void push(Object o) {
        add(o);
    }

    // Информация о стеке
    @Override
    public String toString() {
        return "стек: " + super.toString();
    }
}