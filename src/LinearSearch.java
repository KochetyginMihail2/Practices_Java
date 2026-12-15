public class LinearSearch {
    // Вернуть индекс элемента в массиве
    public static <E> int linearSearch(E[] arr, E target){
        int index = -1;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == target){
                index = i;
                break;
            }
        }
        return index;
    }
}
