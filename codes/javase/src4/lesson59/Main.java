package lesson59;

public class Main {
    public static void main(String[] args) {
        int[] arr = {12, 3, 5, 7};

        int sum = 0;
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        double average = (double) sum / arr.length;

        System.out.println("Cem: " + sum);
        System.out.println("En Boyuk Eded: " + max);
        System.out.println("Orta: " + average);
    }
}