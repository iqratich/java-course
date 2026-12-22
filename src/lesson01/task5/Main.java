package lesson01.task5;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task3.Input.number;
import static lesson01.task3.Input.requireRange;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int n = number(input, "Шестизначное число");
            requireRange(n, 100000, 999999);
            System.out.println(digitSum(n / 1000) == digitSum(n % 1000)
                    ? "Счастливое число" : "Несчастливое число");
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static int digitSum(int n) {
        return n / 100 + n / 10 % 10 + n % 10;
    }
}
