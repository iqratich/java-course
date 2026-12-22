package lesson01.task4;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task3.Input.number;
import static lesson01.task3.Input.requireRange;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(greeting(number(input, "Час")));
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static String greeting(int hour) {
        requireRange(hour, 0, 23);
        if (hour < 6) return "Good Night";
        if (hour < 13) return "Good Morning";
        if (hour < 17) return "Good Day";
        return "Good Evening";
    }
}
