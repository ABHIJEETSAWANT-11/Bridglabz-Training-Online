import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        int number = sc.nextInt();

        // Check natural number
        if (number > 0) {

            // Check each number from 1 to number
            for (long i = 1; i <= number; i++) {

                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }

        } else {
            System.out.println("Not a natural number");
        }

        sc.close();
    }
}