package lesson03.task1;

import java.util.Scanner;

public class Input {
    public static String read(Scanner in, String label) {
        System.out.print(label + ": ");
        if (!in.hasNextLine()) throw new IllegalArgumentException("Недостаточно данных");
        String value = in.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Заполните поле «" + label + "»");
        return value;
    }
}
