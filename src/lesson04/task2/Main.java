package lesson04.task2;

public class Main {
    public static void main(String[] args) {
        System.out.println("2. Минимум пяти: " + minOfFive("В", "Б", "А", "Г", "Д"));
    }

    public static <T extends Comparable<? super T>> T minOfFive(T a, T b, T c, T d, T e) {
        T best = a;
        if (b.compareTo(best) < 0) best = b;
        if (c.compareTo(best) < 0) best = c;
        if (d.compareTo(best) < 0) best = d;
        if (e.compareTo(best) < 0) best = e;
        return best;
    }
}
