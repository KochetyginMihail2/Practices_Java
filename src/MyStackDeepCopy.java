import java.util.ArrayList;

public class MyStackDeepCopy implements Cloneable {
    private ArrayList<Object> list;

    // Конструктор
    public MyStackDeepCopy() {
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
        if (isEmpty()) return null;
        return list.get(list.size() - 1);
    }

    // Возвращает и удаляет последний элемент стека
    public Object pop() {
        if (isEmpty()) return null;
        return list.remove(list.size() - 1);
    }

    // Добавляет элемент в конец стека
    public void push(Object o) {
        list.add(o);
    }

    // Глубокая копия поля list
    @Override
    public Object clone() {
        try {
            MyStackDeepCopy copy = (MyStackDeepCopy) super.clone();
            copy.list = new ArrayList<>(this.list.size());
            for (Object element : this.list) copy.list.add(element);
            return copy;
        } catch (CloneNotSupportedException ex) {
            System.out.println("Копирование провалилось");
            return null;
        }
    }

    // Информация о стеке
    @Override
    public String toString() {
        return "Стек: " + list.toString();
    }
}
