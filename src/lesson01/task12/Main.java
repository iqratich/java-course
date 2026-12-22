package lesson01.task12;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Arrays;
import java.math.BigInteger;
import static lesson01.task9.Main.readArray;
import static lesson01.task7.Main.factorial;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println(Arrays.toString(factorials(readArray(input))));
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Ошибка: проверьте введённые числа");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static BigInteger[] factorials(int[] values) {
        BigInteger[] result = new BigInteger[values.length];
        for (int i = 0; i < values.length; i++) result[i] = factorial(values[i]);
        return result;
    }
}
