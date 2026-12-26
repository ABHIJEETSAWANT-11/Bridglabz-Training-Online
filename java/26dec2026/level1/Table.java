import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        int number = sc.nextInt();
        int start = 6;
        int end = 9;

        // Print multiplication table from 6 to 9
        for (int i = start; i <= end; i++) {
            long result = (long) number * i;

            System.out.println(number + " * " + i + " = " + result);
        }

        sc.close();
    }
}