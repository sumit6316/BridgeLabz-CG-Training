
import java.util.Scanner;

public class NextDayCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int daysInMonth;

        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                daysInMonth = 31;
                break;

            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;

            case 2:
                if ((year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                sc.close();
                return;
        }

        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date");
            sc.close();
            return;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date:",
                          day, month, year);

        sc.close();
    }
}

