import java.util.Scanner;

public class CountDownWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take countdown value
        int counter = sc.nextInt();

        // Print countdown using while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        sc.close();
    }
}