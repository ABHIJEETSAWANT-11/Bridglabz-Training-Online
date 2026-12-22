public class PrimeNum {
    public static void main(String[] args) {
        int count = 0;

        for (int i = 10; i <= 30; i++) {
            boolean isPrime = true;

            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i + " ");
                count++;
            }
        }

        System.out.println("\nCount: " + count);
    }
}