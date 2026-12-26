import java.util.Scanner;

public class Bonus2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary = sc.nextDouble();
        int years = sc.nextInt();
        double bonus = 0;
        double rate = 0.05;

        // Calculate bonus
        if (years > 5) {
            bonus = salary * rate;
        }

        System.out.println("Bonus amount: " + bonus);
        sc.close();
    }
}