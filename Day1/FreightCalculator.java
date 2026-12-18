
import java.util.Scanner;

public class FreightCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Is Hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is Priority? (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                sc.close();
                return;
        }

        double baseCharge = weight * rate;

        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0;
        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs ", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs ", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs ", hazardFee);
        System.out.printf("Priority Total    : Rs ", total);

        sc.close();
    }
}

