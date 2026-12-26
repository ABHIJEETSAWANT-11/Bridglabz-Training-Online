import java.util.Scanner;

public class ArrayTable2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int start = 6;
        int[] multiplicationResult = new int[4];

        // Store results in array
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + start);
        }

        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + start) + " = " + multiplicationResult[i]);
        }

        sc.close();
    }
}