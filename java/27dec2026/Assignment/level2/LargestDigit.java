import java.util.Scanner;

public class LargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long number = sc.nextLong();
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        if (number < 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        // Store digits in array
        do {
            digits[index] = (int) (number % 10);
            number = number / 10;
            index++;

            if (index == maxDigit) {
                break;
            }
        } while (number != 0);

        int largest = 0;
        int second = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] > second && digits[i] != largest) {
                second = digits[i];
            }
        }

        // Check whether second digit exists
        boolean found = false;

        for (int i = 0; i < index; i++) {
            if (digits[i] == second) {
                found = true;
            }
        }

        System.out.println("Largest digit: " + largest);

        if (found) {
            System.out.println("Second largest digit: " + second);
        } else {
            System.out.println("No second largest digit");
        }

        sc.close();
    }
}