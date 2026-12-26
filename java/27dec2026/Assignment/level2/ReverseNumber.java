import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        int temp = number;
        int count = 0;

        do {
            count++;
            temp = temp / 10;
        } while (temp != 0);

        int[] digits = new int[count];
        int[] reverse = new int[count];

        // Store digits in original order
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number = number / 10;
        }

        for (int i = 0; i < reverse.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }

        System.out.print("Reversed number: ");

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        sc.close();
    }
}