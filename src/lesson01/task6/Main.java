package lesson01.task6;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task3.Input.number;
import static lesson01.task3.Input.requireRange;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(fizzBuzz(number(input, "Число")));
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static String fizzBuzz(int n) {
        requireRange(n, 1, 100);
        if (n % 15 == 0) return "Fizz Buzz";
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }
}
