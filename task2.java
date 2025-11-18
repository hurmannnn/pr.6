import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ведіть кількість кутів ");
        int n = scanner.nextInt();//користувач вводить масив а масив це n

        int[] angles = new int[n];
        int sum = 0; //масив де значення кутів і сума

        System.out.println("Введіть значення кожного кута:");
        for (int i = 0; i < n; i++) {
            angles[i] = scanner.nextInt();
            sum += angles[i]; //користувач вводить число і його додають до суми
        }

        int  formula = 180 * (n - 2);//сама формула

        if (sum ==  formula) {
            System.out.println("Багатокутник існує");
        } else {
            System.out.println("Багатокутний не існує"); //якщо сума кутів підходить по формулі і по значенню то багатокутник існує, якщо ні, то ні
        }
    }
}