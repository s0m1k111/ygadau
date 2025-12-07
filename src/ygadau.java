import java.util.Scanner;
import java.util.Random;

public class ygadau {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int chislo = random.nextInt(100) + 1;
        int zero = 0;
        int maxi = 10;

        System.out.println("Я загадал число от 1 до 100");
        System.out.println("У тебя " + maxi + " попыток");

        while (zero < maxi) {
            zero++;
            System.out.print("Попытка номер " + zero + " Твой вариант: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Пожалуйста, введите число");
                scanner.next();
                System.out.print("Твой вариант: ");
            }

            int chikipiki = scanner.nextInt();

            if (chikipiki == chislo) {
                System.out.println("Ты угадал число " + chislo + " за " + zero + " попыток");
                break;
            } else if (chikipiki < chislo) {
                System.out.println("Мое число БОЛЬШЕ чем " + chikipiki);
            } else {
                System.out.println("Мое число МЕНЬШЕ чем " + chikipiki);
            }

            int attemptsLeft = maxi - zero;
            if (attemptsLeft > 0) {
                System.out.println("Осталось попыток: " + attemptsLeft);
            }
        }

        if (zero == maxi) {
            System.out.println("Ты слабак, ты не смог угадать число, за 10 попыток");
            System.out.println("Я загадал число: " + chislo);
        }

        scanner.close();
    }
}
