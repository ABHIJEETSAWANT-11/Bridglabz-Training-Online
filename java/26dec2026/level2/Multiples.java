import java.util.Scanner;

public class Multiples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int limit = 100;

        // Find multiples below 100
        if (number > 0 && number < limit) {
            for (int i = limit - 1; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Invalid number");
        }

        sc.close();
    }
}