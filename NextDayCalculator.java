import java.util.*;

public class NextDayCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int maxDays = 31;

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        }

        day++;

        if (day > maxDays) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        String d = (day < 10) ? "0" + day : "" + day;
        String m = (month < 10) ? "0" + month : "" + month;

        System.out.println("Next Date: " + d + "-" + m + "-" + year);

        sc.close();
    }
}