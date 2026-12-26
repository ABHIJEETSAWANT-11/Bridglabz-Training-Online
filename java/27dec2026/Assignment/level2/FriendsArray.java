import java.util.Scanner;

public class FriendsArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] age = new int[3];
        double[] height = new double[3];

        for (int i = 0; i < age.length; i++) {
            age[i] = sc.nextInt();
            height[i] = sc.nextDouble();

            if (age[i] <= 0 || height[i] <= 0) {
                System.out.println("Invalid input, enter again");
                i--;
            }
        }

        int youngest = 0;
        int tallest = 0;

        // Find youngest and tallest
        for (int i = 1; i < age.length; i++) {
            if (age[i] < age[youngest]) {
                youngest = i;
            }

            if (height[i] > height[tallest]) {
                tallest = i;
            }
        }

        System.out.println("Youngest: " + names[youngest]);
        System.out.println("Tallest: " + names[tallest]);

        sc.close();
    }
}