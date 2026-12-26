import java.util.Scanner;

public class Smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take three numbers
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();

        // Check if first number is smallest
        boolean result = number1 < number2 && number1 < number3;

        System.out.println("Is the first number the smallest? " + result);

        sc.close();
    }
}