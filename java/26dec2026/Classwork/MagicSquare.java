public class MagicSquare {
    public static void main(String[] args) {

        int[][] arr = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };

        int n = arr.length;
        int target = 0;

        // First row sum
        for (int i = 0; i < n; i++) {
            target += arr[0][i];
        }

        // Check rows and columns
        for (int i = 0; i < n; i++) {

            int rowSum = 0;
            int colSum = 0;

            for (int j = 0; j < n; j++) {
                rowSum += arr[i][j];
                colSum += arr[j][i];
            }

            if (rowSum != target || colSum != target) {
                System.out.println("Not Magic");
                return;
            }
        }

        // Check both diagonals
        int d1 = 0;
        int d2 = 0;

        for (int i = 0; i < n; i++) {
            d1 += arr[i][i];
            d2 += arr[i][n - 1 - i];
        }

        if (d1 != target || d2 != target) {
            System.out.println("Not Magic");
            return;
        }

        System.out.println("Magic Square Check: Valid (Target Sum: "
                + target + ")");
    }
}