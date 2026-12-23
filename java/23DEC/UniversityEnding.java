import java.util.Scanner;

public class UniversityEnding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter subject 1 marks:");
        int a = sc.nextInt();

        System.out.println("Enter subject 2 marks:");
        int b = sc.nextInt();

        System.out.println("Enter subject 3 marks:");
        int c = sc.nextInt();

        double percentage = ((a + b + c) / 300.0) * 100;
        double score = percentage / 10.0;

        String distinction;

        if (a >= 40 && b >= 40 && c >= 40) {

            if (score >= 8.5 && (a >= 50 && b >= 50 && c >= 50)) {
                distinction = "First Division with Distinction";
            }
            else if (score >= 6.0) {
                distinction = "First Division";
            }
            else if (score >= 4.0) {
                distinction = "Pass";
            }
            else {
                distinction = "Fail";
            }

        } else {
            distinction = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s",
                percentage, score, distinction);

        sc.close();
    }
}