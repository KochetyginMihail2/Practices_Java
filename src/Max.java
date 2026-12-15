public class Max {
    // Получить максимальный элемент массива
    public static <E extends Comparable<E>> E max(E[] arr){
        if (arr == null || arr.length == 0) return null;

        E result = arr[0];
        for (int i = 1; i < arr.length; i++){
            if (arr[i].compareTo(result) > 0){
                result = arr[i];
            }
        }
        return result;
    }

    // Тестирование метода
    public static void main(String[] args){
        Circle[] circles = {
            new Circle(5.5),
            new Circle(12.3),
            new Circle(3.0),
            new Circle(8.7)
        };

        Circle largest = max(circles);
        System.out.println("Наибольший круг: " + largest);
    }
}
