import java.util.Scanner;

public class CountdownFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take countdown value
        int counter = sc.nextInt();

        // Print countdown using for loop
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        sc.close();
    }
}