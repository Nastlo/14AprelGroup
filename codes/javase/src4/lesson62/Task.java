package lesson62;

public class Task {

    static int enKicik(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }

    static int enKicik3(int a, int b, int c) {
        int kicik = enKicik(a, b);
        return enKicik(kicik, c);
    }

    public static void main(String[] args) {
        System.out.println(enKicik(5, 3));
        System.out.println(enKicik3(8, 2, 6));
    }
}
