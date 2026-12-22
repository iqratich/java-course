package lesson04.task3;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {8, 2, 4, 1, 5};
        System.out.println("3. Среднее: " + average(numbers));
        try {
            average(new Integer[0]);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void requireElements(Object[] values) {
        if (values.length == 0) throw new IllegalArgumentException("Пустой массив");
    }

    public static <T extends Number> double average(T[] values) {
        requireElements(values);
        double sum = 0;
        for (T value : values) sum += value.doubleValue();
        return sum / values.length;
    }
}
