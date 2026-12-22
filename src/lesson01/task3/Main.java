package lesson01.task3;

import java.util.NoSuchElementException;
import java.util.Scanner;
import static lesson01.task3.Input.number;
import static lesson01.task3.Input.requireRange;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int n = number(input, "Четырёхзначное число");
            requireRange(n, 1000, 9999);
            System.out.println(new StringBuilder(String.valueOf(n)).reverse());
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
