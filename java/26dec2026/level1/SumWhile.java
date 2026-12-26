import java.util.Scanner;

public class SumWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        int number = sc.nextInt();

        // Check natural number
        if (number > 0) {

            // Calculate sum using formula
            long formulaSum = (long) number * (number + 1L) / 2;
            long sum = 0;
            long i = 1;

            // Calculate sum using while loop
            while (i <= number) {
                sum = sum + i;
                i++;
            }

            // Compare both results
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + sum);
            System.out.println("Both results are equal: " + (sum == formulaSum));

        } else {
            System.out.println("Not a natural number");
        }

        sc.close();
    }
}