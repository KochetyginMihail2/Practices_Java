public class GenericStack<E> {
    private E[] arr;
    private int size;

    // Конструктор
    @SuppressWarnings("unchecked")
    public GenericStack(){
        arr = (E[]) new Object[8];
        size = 0;
    }

    // Геттер
    public int getSize() {  
        return size;  
    }
    
    // Получить последний элемент
    public E peek() {  
        if (size == 0) return null;
        return arr[size - 1];  
    }  

    // Добавить элемент в конец
    @SuppressWarnings("unchecked")
    public void push(E o) {  
        if (size == arr.length) {
            E[] newArr = (E[]) new Object[arr.length * 2];
            System.arraycopy(arr, 0, newArr, 0, arr.length);
            arr = newArr;
        }
        arr[size] = o;
        size++;
    }  

    // Удалить и вернуть последний элемент
    public E pop() {  
        if (isEmpty()) return null;
        E elem = arr[size - 1];
        arr[size - 1] = null;
        size--;
        return elem; 
    }

    // Проверить на пустоту
    public boolean isEmpty() {  
        return size == 0;  
    } 

    // Информация о стеке
    @Override  
    public String toString() {  
        StringBuilder sb = new StringBuilder("Стек: [");
        for (int i = 0; i < size; i++) {
            sb.append(arr[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }  
} 