import java.util.*;

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Taxable Income: ");
        double income = sc.nextDouble();

        double baseTax = 0;

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
            baseTax += 500000 * 0.10;
            baseTax += 400000 * 0.05;
        } else if (income > 700000) {
            baseTax += (income - 700000) * 0.10;
            baseTax += 400000 * 0.05;
        } else if (income > 300000) {
            baseTax += (income - 300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double takeHome = income - totalTax;

        System.out.printf("Base Tax       : Rs ", baseTax);
        System.out.printf("Cess (4%%)      : Rs ", cess);
        System.out.printf("Total Tax      : Rs ", totalTax);
        System.out.printf("Net Take-Home  : Rs ", takeHome);

        sc.close();
    }
}
