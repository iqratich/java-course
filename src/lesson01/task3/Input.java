package lesson01.task3;

import java.util.Scanner;

public class Input {
    public static int number(Scanner input, String prompt) {
        System.out.print(prompt + ": ");
        return input.nextInt();
    }

    public static void requireRange(int n, int min, int max) {
        if (n < min || n > max) throw new IllegalArgumentException("Введите число от " + min + " до " + max);
    }
}
