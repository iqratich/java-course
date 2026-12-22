package lesson01.task8;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task3.Input.number;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int a = number(input, "Первая граница");
            int b = number(input, "Вторая граница");
            for (long i = Math.max(2, Math.min(a, b)); i <= Math.max(a, b); i++) {
                if (isPrime((int) i)) System.out.print(i + " ");
            }
            System.out.println();
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; d <= n / d; d++) {
            if (n % d == 0) return false;
        }
        return true;
    }
}
