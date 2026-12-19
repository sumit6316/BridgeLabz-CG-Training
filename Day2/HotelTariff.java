
import java.util.Scanner;

public class HotelTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season? (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend? (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast? (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double baseRate;

        switch (room) {
            case 'S':
                baseRate = 2500;
                break;

            case 'D':
                baseRate = 4000;
                break;

            case 'U':
                baseRate = 7000;
                break;

            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }

        if (peak) {
            baseRate = baseRate * 1.25;
        }

        double nightlyRate = baseRate;

        if (weekend) {
            nightlyRate += 500;
        }

        if (breakfast) {
            nightlyRate += 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs ", nightlyRate);
        System.out.printf("Night Total: Rs ",
                          nights, totalBill);

        sc.close();
    }
}

