public class LeftShiftArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};

        int n = arr.length;
        int k = 2;
        k = k % n;

        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i + k) % n];
        }

        System.out.print("Updated Shelf: ");

        for (int i = 0; i < n; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}