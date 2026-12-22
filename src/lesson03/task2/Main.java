package lesson03.task2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            City city = new City();
            city.input(in);
            city.print();
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: неверный формат числа");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
