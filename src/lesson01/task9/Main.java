package lesson01.task9;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Arrays;
import static lesson01.task3.Input.number;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int[] values = readArray(input);
            long sum = 0;
            for (int value : values) sum += value;
            System.out.println(Arrays.toString(values));
            System.out.println("Сумма: " + sum);
            System.out.println("Среднее: " + (double) sum / values.length);
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static int[] readArray(Scanner input) {
        int size = number(input, "Размер массива");
        if (size <= 0) throw new IllegalArgumentException("Размер должен быть положительным");
        int[] values = new int[size];
        System.out.print("Введите элементы через пробел: ");
        for (int i = 0; i < size; i++) values[i] = input.nextInt();
        return values;
    }
}
