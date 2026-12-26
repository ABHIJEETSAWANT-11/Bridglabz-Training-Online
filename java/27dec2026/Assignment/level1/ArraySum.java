import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];
        double total = 0.0;
        int index = 0;

        // Store numbers until zero or negative input
        while (true) {
            if (index == arr.length) {
                break;
            }

            double number = sc.nextDouble();

            if (number <= 0) {
                break;
            }

            arr[index] = number;
            index++;
        }

        for (int i = 0; i < index; i++) {
            System.out.println(arr[i]);
            total = total + arr[i];
        }

        System.out.println("Total: " + total);

        sc.close();
    }
}