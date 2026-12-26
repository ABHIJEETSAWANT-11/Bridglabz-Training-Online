import java.util.Scanner;

public class vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take age as input
        int age = sc.nextInt();
        int votingAge = 18;

        // Check voting eligibility
        if (age >= votingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        sc.close();
    }
}