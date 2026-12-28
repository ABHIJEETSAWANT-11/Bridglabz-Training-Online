public class UniqueMatches {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        int i = 0, j = 0;

        System.out.print("Unique Shared Codes: ");

        while (i < a.length && j < b.length) {

            if (i > 0 && a[i] == a[i - 1]) {
                i++;
                continue;
            }

            if (a[i] == b[j]) {
                System.out.print(a[i] + " ");
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }
    }
}