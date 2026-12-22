package lesson03.task1;

import java.util.Scanner;
import java.time.format.DateTimeParseException;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            Person person = new Person();
            person.input(in);
            person.print();
        } catch (NumberFormatException | DateTimeParseException e) {
            System.out.println("Ошибка: неверный формат числа или даты");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
