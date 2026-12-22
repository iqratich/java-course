package lesson03.task4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            System.out.println("Первая дробь");
            Fraction a = Fraction.input(in);
            System.out.println("Вторая дробь");
            Fraction b = Fraction.input(in);
            System.out.print("Сумма: ");
            a.add(b).print();
            System.out.print("Разность: ");
            a.subtract(b).print();
            System.out.print("Произведение: ");
            a.multiply(b).print();
            System.out.println("Частное: " + a.divide(b));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: неверный формат числа");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
