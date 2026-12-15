import java.util.ArrayList;

public class GenericStackArrayList<E> extends ArrayList<E> {
    // Конструктор
    public GenericStackArrayList() {
        super();
    }

    // Количество элементов (дублирует размер ArrayList)
    public int getSize() {
        return size();
    }

    // Получить последний элемент
    public E peek() {
        if (isEmpty()) return null;
        return get(size() - 1);
    }

    // Добавить элемент в конец
    public void push(E o) {
        add(o);
    }

    // Удалить и вернуть последний элемент
    public E pop() {
        if (isEmpty()) return null;
        return remove(size() - 1);
    }

    // Проверить на пустоту
    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    // Информация о стеке
    @Override
    public String toString() {
        return "Стек: " + super.toString();
    }
}