import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int power = sc.nextInt();
        int result = 1;

        // Calculate power
        if (number > 0 && power > 0) {
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            System.out.println("Result: " + result);
        } else {
            System.out.println("Enter positive numbers");
        }

        sc.close();
    }
}