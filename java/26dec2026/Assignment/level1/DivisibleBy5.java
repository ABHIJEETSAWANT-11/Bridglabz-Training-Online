import java.util.Scanner;

public class DivisibleBy5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        int number = sc.nextInt();
        int divisor = 5;

        // Check divisibility
        boolean result = number % divisor == 0;

        System.out.println("Is the number " + number + " divisible by 5? " + result);

        sc.close();
    }
}