package lesson01.task7;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.math.BigInteger;
import static lesson01.task3.Input.number;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(factorial(number(input, "Число")));
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static BigInteger factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Факториал отрицательного числа не определён");
        BigInteger result = BigInteger.ONE;
        for (long i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
        return result;
    }
}
