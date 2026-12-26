import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double weight = sc.nextDouble();
        double height = sc.nextDouble();

        // Convert height into meters
        height = height / 100;

        if (height > 0 && weight > 0) {
            double bmi = weight / (height * height);

            System.out.printf("BMI: %.2f%n", bmi);

            if (bmi < 18.5) {
                System.out.println("Underweight");
            } else if (bmi < 25) {
                System.out.println("Normal");
            } else if (bmi < 40) {
                System.out.println("Overweight");
            } else {
                System.out.println("Obese");
            }
        } else {
            System.out.println("Invalid input");
        }

        sc.close();
    }
}