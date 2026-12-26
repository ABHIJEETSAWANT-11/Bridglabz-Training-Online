import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        int number = sc.nextInt();

        // Check positive integer
        if (number > 0 && number <= 20) {
            long factorial = 1;
            int i = 1;

            // Calculate factorial using while loop
            while (i <= number) {
                factorial = factorial * i;
                i++;
            }

            System.out.println("Factorial: " + factorial);

        } else {
            System.out.println("Enter a positive integer between 1 and 20");
        }

        sc.close();
    }
}