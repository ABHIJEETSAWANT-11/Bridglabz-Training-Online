import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        String[] arr = new String[number + 1];

        // Store FizzBuzz results
        for (int i = 0; i < arr.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                arr[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                arr[i] = "Fizz";
            } else if (i % 5 == 0) {
                arr[i] = "Buzz";
            } else {
                arr[i] = String.valueOf(i);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Position " + i + " = " + arr[i]);
        }

        sc.close();
    }
}