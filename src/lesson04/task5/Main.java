package lesson04.task5;

import static lesson04.task3.Main.requireElements;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {8, 2, 4, 1, 5};
        System.out.println("5. Минимум: " + min(numbers));
        try {
            min(new Integer[0]);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static <T extends Comparable<? super T>> T min(T[] values) {
        requireElements(values);
        T best = values[0];
        for (T value : values) {
            if (value.compareTo(best) < 0) best = value;
        }
        return best;
    }
}
