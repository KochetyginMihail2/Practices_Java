public class Max2D {
    // Получить максимальный элемент двумерного массива
    public static <E extends Comparable<E>> E max(E[][] arr){
        E result = null;
        if (arr == null || arr.length == 0) return result;
        
        for (E[] subarr: arr){
            if (subarr == null || subarr.length == 0) continue;

            for (E elem: subarr){
                if (elem == null) continue;
                if (result == null || elem.compareTo(result) > 0) result = elem;
            }
        }
        return result;
    }
}
