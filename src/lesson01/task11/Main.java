package lesson01.task11;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task3.Input.number;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(rangeSum(number(input, "Первая граница"),
                    number(input, "Вторая граница")));
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static long rangeSum(int a, int b) {
        long count = Math.abs((long) b - a) + 1;
        return ((long) a + b) * count / 2;
    }
}
