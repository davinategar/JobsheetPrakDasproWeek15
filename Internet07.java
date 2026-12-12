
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
    }
}
