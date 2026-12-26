import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize variables
        double total = 0.0;
        double number = sc.nextDouble();

        // Add numbers until user enters zero
        while (number != 0) {
            total = total + number;
            number = sc.nextDouble();
        }

        System.out.println("Total: " + total);

        sc.close();
    }
}