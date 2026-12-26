import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int originalNumber = number;
        int sum = 0;

        // Find sum of cubes of digits
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum = sum + digit * digit * digit;
            originalNumber = originalNumber / 10;
        }

        if (number >= 0 && sum == number) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}