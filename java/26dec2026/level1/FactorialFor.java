import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        int number = sc.nextInt();

        // Check positive integer
        if (number > 0 && number <= 20) {
            long factorial = 1;

            // Calculate factorial using for loop
            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }

            System.out.println("Factorial: " + factorial);

        } else {
            System.out.println("Enter a positive integer between 1 and 20");
        }

        sc.close();
    }
}