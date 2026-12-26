import java.util.Scanner;

public class Friends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int amarAge = sc.nextInt();
        int akbarAge = sc.nextInt();
        int anthonyAge = sc.nextInt();

        double amarHeight = sc.nextDouble();
        double akbarHeight = sc.nextDouble();
        double anthonyHeight = sc.nextDouble();

        // Find youngest
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Amar is youngest");
        }
        if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Akbar is youngest");
        }
        if (anthonyAge <= amarAge && anthonyAge <= akbarAge) {
            System.out.println("Anthony is youngest");
        }

        // Find tallest
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Amar is tallest");
        }
        if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Akbar is tallest");
        }
        if (anthonyHeight >= amarHeight && anthonyHeight >= akbarHeight) {
            System.out.println("Anthony is tallest");
        }

        sc.close();
    }
}