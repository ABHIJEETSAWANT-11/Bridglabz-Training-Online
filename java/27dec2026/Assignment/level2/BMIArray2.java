import java.util.Scanner;

public class BMIArray2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < personData.length; i++) {
            personData[i][0] = sc.nextDouble();
            personData[i][1] = sc.nextDouble();

            if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                System.out.println("Invalid input, enter again");
                i--;
            }
        }

        // Calculate BMI and status
        for (int i = 0; i < personData.length; i++) {
            double h = personData[i][1] / 100;
            personData[i][2] = personData[i][0] / (h * h);

            double bmi = personData[i][2];

            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25) {
                weightStatus[i] = "Normal";
            } else if (bmi < 40) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < personData.length; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Height: " + personData[i][1]);
            System.out.println("Weight: " + personData[i][0]);
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }

        sc.close();
    }
}