package lesson04.task6;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {8, 2, 4, 1, 5};
        sort(numbers);
        System.out.println("6. После сортировки: " + Arrays.toString(numbers));
    }

    public static <T extends Comparable<? super T>> void sort(T[] values) {
        for (int i = 1; i < values.length; i++) {
            T current = values[i];
            int j = i;
            while (j > 0 && values[j - 1].compareTo(current) > 0) {
                values[j] = values[j - 1];
                j--;
            }
            values[j] = current;
        }
    }
}
