
import java.util.Scanner;

public class RectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone 1 coordinates:");
        System.out.print("x1, y1: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.print("x2, y2: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Enter Zone 2 coordinates:");
        System.out.print("x3, y3: ");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        System.out.print("x4, y4: ");
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();

        double width = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            double area = width * height;

            System.out.printf(
                "Zones Overlap: Yes | Overlap Area: sq.m",
                area
            );
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0.00 sq.m");
        }

        sc.close();
    }
}
