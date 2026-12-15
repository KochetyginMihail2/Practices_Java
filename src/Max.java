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
}
