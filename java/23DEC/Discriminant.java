public class Discriminant {
    public static void main(String[] args) {
        double a = 1, b = -5, c = 6;

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f", root1, root2);
        }
        else if (d == 0) {
            double root = -b / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
            System.out.printf("Root: %.2f", root);
        }
        else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)", d);
        }
    }
}