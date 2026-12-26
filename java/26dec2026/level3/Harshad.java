import java.util.Scanner;

public class Harshad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int temp = number;
        int sum = 0;

        // Find sum of digits
        while (temp != 0) {
            sum = sum + temp % 10;
            temp = temp / 10;
        }

        if (number > 0 && number % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        sc.close();
    }
}