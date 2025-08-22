import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");

        int[] payments = {1500, 2000, 1200, 1800, 2500};
        int totalExpenses = 0;
        for (int payment : payments) {
            totalExpenses += payment;
        }
        System.out.println("Сумма трат за месяц составила " + totalExpenses + " рублей");

        System.out.println("Задача 2");
        int[] weekPayments = {1500, 2000, 1200, 1800, 2500};
        int minPayment = weekPayments[0];
        int maxPayment = weekPayments[0];

        for (int i = 1; i < weekPayments.length; i++) {
            if (weekPayments[i] < minPayment) {
                minPayment = weekPayments[i];
            }
            if (weekPayments[i] > maxPayment) {
                maxPayment = weekPayments[i];
            }
        }

        System.out.println("Минимальная сумма трат за неделю составила " + minPayment + " рублей.");
        System.out.println("Максимальная сумма трат за неделю составила " + maxPayment + " рублей.");

        System.out.println("Задача 3");
        int[] weeklyPayments = {1500, 2000, 1200, 1800, 2500};
        int totalSum = 0;
        for (int payment : weeklyPayments) {
            totalSum += payment;
        }
        double averagePayment = (double) totalSum / weeklyPayments.length;
        System.out.println("Средняя сумма трат за месяц составила " + averagePayment + " рублей.");

        System.out.println("Задача 4");
        char[] reverseFullName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        char[] fullName = new char[reverseFullName.length];
        for (int i = reverseFullName.length-1; i >=0; i--) {
            fullName[reverseFullName.length - i - 1] = reverseFullName[i];
        }
        System.out.println(Arrays.toString(fullName));

        for (int i = 0; i < reverseFullName.length/2; i++) {
            char lastSymbol = reverseFullName[reverseFullName.length - i - 1];
            reverseFullName[reverseFullName.length - i - 1] = reverseFullName[i];
            reverseFullName[i] = lastSymbol;
        }
        System.out.println(Arrays.toString(fullName));
    }
}



