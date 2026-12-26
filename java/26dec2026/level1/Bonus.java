import java.util.Scanner;

public class Bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take salary and years of service
        double salary = sc.nextDouble();
        int years = sc.nextInt();

        double bonusRate = 0.05;
        double bonus = 0;
        int requiredYears = 5;

        // Calculate bonus
        if (years > requiredYears) {
            bonus = salary * bonusRate;
        }

        System.out.println("Bonus amount: " + bonus);

        sc.close();
    }
}