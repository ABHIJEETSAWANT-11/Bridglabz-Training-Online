import java.util.Scanner;

public class LargestDigit2 {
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

        do {
            // Increase array size
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            digits[index] = (int) (number % 10);
            number = number / 10;
            index++;

        } while (number != 0);

        int largest = -1;
        int second = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] > second && digits[i] != largest) {
                second = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);

        if (second == -1) {
            System.out.println("No second largest digit");
        } else {
            System.out.println("Second largest digit: " + second);
        }

        sc.close();
    }
}