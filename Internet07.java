
import java.util.Scanner;

public class Internet07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] testResult = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResult[i] = sc.nextDouble();

            if (testResult[i] == 0) {
                failedCount++;
            }
        }

        System.out.println("Failed tests: " + failedCount);

        double average = calculateAverage(testResult, failedCount);
        System.out.println("Average speed: " + average);

        String status = determineStatus(average);
        System.out.println("Status: " + status);
    }

    public static double calculateAverage(double[] testResult, int failedCount) {
        double total = 0;
        int successCount = testResult.length - failedCount;

        for (double value : testResult) {
            total += value;
        }

        if (successCount == 0) {
            return 0;
        }

        return total / successCount;
    }

    public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }
}
