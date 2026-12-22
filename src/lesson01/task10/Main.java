package lesson01.task10;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task9.Main.readArray;
import static lesson01.task3.Input.number;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int[] values = readArray(input);
            int target = number(input, "Искомое число");
            int count = 0;
            for (int value : values) {
                if (value == target) count++;
            }
            System.out.println("Количество: " + count);
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
