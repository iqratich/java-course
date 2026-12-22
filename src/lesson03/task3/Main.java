package lesson03.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            Country country = new Country();
            country.input(in);
            country.print();
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: неверный формат числа");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
