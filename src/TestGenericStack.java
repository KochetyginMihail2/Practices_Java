import java.util.Scanner;

public class TestGenericStack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GenericStackArrayList<String> stack = new GenericStackArrayList<>();

        System.out.println("Введите пять строк:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Строка " + i + ": ");
            String line = input.nextLine();
            stack.push(line);
        }

        System.out.println("\nСтек целиком: " + stack);
        System.out.println("Вывод в обратном порядке:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

        input.close();
    }
}
