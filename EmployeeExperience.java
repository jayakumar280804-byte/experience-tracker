import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class EmployeeExperience {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of companies: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        int totalYears = 0;
        int totalMonths = 0;
        int totalDays = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\n--- Company " + (i + 1) + " ---");

            System.out.print("Enter company name: ");
            String company = sc.nextLine().trim();

            System.out.print("Enter start date (yyyy-mm-dd): ");
            LocalDate startDate = LocalDate.parse(sc.nextLine().trim());

            System.out.print("Enter end date (yyyy-mm-dd): ");
            LocalDate endDate = LocalDate.parse(sc.nextLine().trim());

            Period p = Period.between(startDate, endDate);

            System.out.println(company + " experience : "
                    + p.getYears() + " Years "
                    + p.getMonths() + " Months "
                    + p.getDays() + " Days");

            totalYears += p.getYears();
            totalMonths += p.getMonths();
            totalDays += p.getDays();
        }

        // Normalize total experience properly
        totalMonths += totalDays / 30;
        totalDays = totalDays % 30;

        totalYears += totalMonths / 12;
        totalMonths = totalMonths % 12;

        System.out.println("\n====================");
        System.out.println("TOTAL EXPERIENCE :");
        System.out.println(totalYears + " Years "
                + totalMonths + " Months "
                + totalDays + " Days");

        sc.close();
    }
}