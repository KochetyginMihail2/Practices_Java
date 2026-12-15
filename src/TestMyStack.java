import java.util.Scanner;

public class TestMyStack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyStackArrayList stack = new MyStackArrayList();

        System.out.println("Введите пять строк:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Строка " + i + ": ");
            String line = scanner.nextLine();
            stack.push(line);
        }

        System.out.println("\nВывод в обратном порядке:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

        scanner.close();
    }
}
