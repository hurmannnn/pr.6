import java.util.Random;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = scanner.nextInt(); //користувач вводить масив а масив це n

        int[] array = new int[n];
        int even = 0;
        int odd = 0; // масив, парні та непарні

        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(999); //генерує число від одного до 998

            if (array[i] % 2 == 0) //якщо ділиться на 2, то парне
                even++;
            else
                odd++; //якщо ні то непарне
        }
        for (int a : array) {
            System.out.print(a + " ");
        }//проходиться по всім елементам масиву і виводить їх через пробіл, а - це те у що записують кожний елемент масу на якісь час

        System.out.println("Парних: " + even);
        System.out.println("Непарних: " + odd);
    }
}