public class ElectricityAudit1 {
    public static void main(String[] args) {
        int[] months = {180,220,195,310,275,200};
        int peak = 0;
        int sum = 0;
        double average = 0;
        int count = 0;
        int month = 0;

        for(int i = 0; i < 6; i++) {
            if(months[i] > peak) {
                peak = months[i];
                month = i + 1;
        }
        sum = sum + months[i];
        }

        average = (double) sum / 6;

        for(int i = 0; i < 6; i++) {
        if(average < months[i]) {
        count++;
        }
        }
        System.out.printf("6-Month Average: %.2f units%n", average);
        System.out.println("Peak Month: Month " + month + " (" + peak + " units)");
        System.out.println("Above-Average Months: " + count);
    }
}