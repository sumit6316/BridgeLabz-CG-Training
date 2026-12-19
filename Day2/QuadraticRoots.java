
import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
            sc.close();
            return;
        }

        double D = b * b - 4 * a * c;

        System.out.printf("Discriminant: ", D);

        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);

            System.out.println("Nature: Two Real Roots");

            System.out.printf("Root 1,Root 2: ",
                              root1, root2);

        } else if (D == 0) {
            double root = -b / (2 * a);

            System.out.println("Nature: Equal Real Roots");

            System.out.printf("Root:", root);

        } else {
            System.out.println("Nature: Complex (No Real Roots)");
        }

        sc.close();
    }
}

