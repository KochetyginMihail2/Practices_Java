import java.util.ArrayList;

public class Unique {
    // Вернуть список без дубликатов
    public static <E> ArrayList<E> withoutDuplicates(ArrayList<E> lst){
        ArrayList<E> result = new ArrayList<>();
        for (E elem : lst){
            if (!result.contains(elem))
                result.add(elem);
        }
        return result;
    }
}
