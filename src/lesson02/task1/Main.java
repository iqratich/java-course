package lesson02.task1;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point();
        Point p2 = new Point(3, 4);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p1.distanceTo(p2));
        System.out.println(new Point(1, 2).equals(new Point(1, 2))); // true
        System.out.println("Создано точек: " + Point.getCount());     // 4
    }
}
