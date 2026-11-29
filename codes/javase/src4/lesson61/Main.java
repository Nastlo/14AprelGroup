package lesson61;

public class Main {
    public static void main(String[] args) {

        int cem = 0;
        long hasil = 1;

        for (int i = 1; i <= 200; i++) {

            if (i % 3 == 0) {
                cem += i;
                hasil *= i;
            }
        }

        System.out.println("Ferq: " + (hasil - cem));


        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                continue;
            }
            System.out.println(i);
        }
    }
}