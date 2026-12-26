public class PrimeFactors {
    public static void main(String[] args) {

        int n = 360;
        System.out.println("prime factors of 360 :");
        // Remove all factors of 2
        while (n % 2 == 0) {
            System.out.print(2 + " ");
            n = n / 2;
        }

        // Check only odd divisors
        for (int i = 3; i <= n; i += 2) {

            while (n % i == 0) {
                System.out.print(i + " ");
                n = n / i;
            }
        }
    }
}