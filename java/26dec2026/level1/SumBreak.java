import java.util.Scanner;

public class SumBreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize total
        double total = 0.0;

        // Take input until zero or negative number
        while (true) {
            double number = sc.nextDouble();

            if (number <= 0) {
                break;
            }

            total = total + number;
        }

        System.out.println("Total: " + total);

        sc.close();
    }
}