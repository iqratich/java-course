package lesson01.task2;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Два числа: ");
            double a = Double.parseDouble(input.next().replace(',', '.'));
            double b = Double.parseDouble(input.next().replace(',', '.'));
            System.out.println("Сумма: " + (a + b));
            System.out.println("Разность: " + (a - b));
            System.out.println("Произведение: " + (a * b));
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
