
import java.util.Scanner;

public class Employee_07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int numEmployees = sc.nextInt();

        String[] names = new String[numEmployees];
        int[][] workingHours = new int[numEmployees][5];

        for (int i = 0; i < numEmployees; i++) {
            System.out.println("\nEmployee #" + (i + 1));

            System.out.print("Enter name: ");
            names[i] = sc.next();

            for (int j = 0; j < 5; j++) {
                System.out.print("Day " + (j + 1) + " hours: ");
                workingHours[i][j] = sc.nextInt();

                while (workingHours[i][j] < 0 || workingHours[i][j] > 12) {
                    System.out.println("Invalid hours, please try again!");
                    System.out.print("Day " + (j + 1) + " hours: ");
                    workingHours[i][j] = sc.nextInt();
                }
            }
        }

        System.out.println("\n--- Employee Summary ---");

        for (int i = 0; i < numEmployees; i++) {
            int total = 0;

            for (int j = 0; j < 5; j++) {
                total += workingHours[i][j];
            }

            int maxHours = findMaxHours(workingHours[i]);
            String status = determineOvertimeStatus(total);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total hours: " + total);
            System.out.println("Maximum hours in one day: " + maxHours);
            System.out.println("Status: " + status);
        }

        System.out.println("\n--- Total Working Hours Per Day ---");

        int highestTotal = 0;
        int highestDay = 0;

        for (int j = 0; j < 5; j++) {
            int dayTotal = 0;

            for (int i = 0; i < numEmployees; i++) {
                dayTotal += workingHours[i][j];
            }

            System.out.println("Day " + (j + 1) + ": " + dayTotal + " hours");

            if (dayTotal > highestTotal) {
                highestTotal = dayTotal;
                highestDay = j + 1;
            }
        }

        System.out.println("Day with highest total: Day " + highestDay);
        System.out.println("Highest total hours: " + highestTotal);

    }

    public static int findMaxHours(int[] hours) {
        int max = hours[0];

        for (int i = 1; i < hours.length; i++) {
            if (hours[i] > max) {
                max = hours[i];
            }
        }

        return max;
    }

    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }
}
