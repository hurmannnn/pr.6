import java.util.Random;
import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = scanner.nextInt(); //користувач вводить що буде в елементі масиву, числа

        int[] array = new int[n]; //сам масив

        for (int i = 0; i < array.length; i++)
            array[i] = random.nextInt(334); //масив набуває значен до 333

        System.out.println("Масив :");
        for (int a : array)
            System.out.print(a + " "); //виводить перелік масиву через пробіл

        System.out.print("Значення, яек треба змінити: ");
        int oldVal = scanner.nextInt();

        System.out.print("Нове значення: ");
        int newVal = scanner.nextInt();

        for (int i = 0; i < array.length; i++)
            if (array[i] == oldVal) //старе число
                array[i] = newVal;//нове число
// якщо елемент = старому, то воно змінюється на нове
        System.out.println("Новий масив:");
        for (int x : array) System.out.print(x + " "); //виводиться масив після заміни, усе через пробіл
    }
}