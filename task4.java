public class task4 {
    public static void main(String[] args) {
        int count = 0; //це повністю пов'язано зі строкою 13, рахунок з 0

        for (int i = 0; i <= 90; i++) { //проходить усі значення від 0 до 90
            double sinValue = Math.sin(Math.toRadians(i)); //перетворення градусів у радіани і обчислення синусу

            System.out.printf("sin(%d) = %.4f   ", i, sinValue); //виводиться синус з 4ма знаками після коми
            count++;

            if (count == 5) {
                System.out.println();
                count = 0; //якщо введенро 5 значень, то вони переходять на іншу строку і починається з нуля
            }
        }
    }

}
