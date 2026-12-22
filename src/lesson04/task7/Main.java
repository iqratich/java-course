package lesson04.task7;

import static lesson04.task6.Main.sort;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {8, 2, 4, 1, 5};
        sort(numbers);
        System.out.println("7. Индекс числа 5: " + binarySearch(numbers, 5));
        System.out.println("Индекс числа 10: " + binarySearch(numbers, 10));
    }

    public static <T extends Comparable<? super T>> int binarySearch(T[] values, T key) {
        int left = 0;
        int right = values.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            int comparison = values[middle].compareTo(key);
            if (comparison == 0) return middle;
            if (comparison < 0) left = middle + 1;
            else right = middle - 1;
        }
        return -1;
    }
}
