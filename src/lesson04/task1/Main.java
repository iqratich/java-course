package lesson04.task1;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Максимум трёх: " + maxOfThree(1.5, 4.5, 2.0));
    }

    public static <T extends Comparable<? super T>> T maxOfThree(T a, T b, T c) {
        T best = a.compareTo(b) >= 0 ? a : b;
        return best.compareTo(c) >= 0 ? best : c;
    }
}
