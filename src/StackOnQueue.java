import java.util.LinkedList;
import java.util.Queue;
import java.util.EmptyStackException;

public class StackOnQueue {
    private Queue<Integer> q1;
    private Queue<Integer> q2;

    // Конструктор
    public StackOnQueue() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    // Помещает элемент x на вершину стека
    public void push(int x) {
        q2.offer(x);
        while (!q1.isEmpty()) q2.offer(q1.poll());
        q1 = q2;
        q2 = new LinkedList<>();
    }

    // Удаляет элемент с вершины стека и возвращает его
    public int pop() {
        if (empty()) throw new EmptyStackException();
        return q1.poll();
    }

    // Возвращает элемент на вершине стека
    public int top() {
        if (empty()) throw new EmptyStackException();
        return q1.peek();
    }

    // Проверяет стек на пустоту
    public boolean empty() {
        return q1.isEmpty();
    }

    // Информация о стеке
    @Override
    public String toString() {
        if (empty()) return "[]";

        StringBuilder sb = new StringBuilder("[");
        int n = q1.size();
        for (int i = 0; i < n; i++) {
            int val = q1.poll();
            sb.append(val);
            if (i < n - 1) sb.append(", ");
            q1.offer(val);
        }
        sb.append("]");
        return sb.toString();
    }
}