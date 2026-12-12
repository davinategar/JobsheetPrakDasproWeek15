# PRACTICE JOBSHEET1D Arrays, 2D Arrays, and Functions — Session 15

Name: Davina Tegar Putri Ervia

NIM: 264107020083

GitHub: https://github.com/davinategar

## 1. Objectives

- Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays,and functions in Java.
- Students are able to choose the right array structure (1D or 2D) based on the needs of a casestudy.
- Students are able to separate program logic into functions that are called from main.

## 2. Assignments

### 1.1. Assignment 1 : Internet Speed Evaluation for One Customer

**The code:**

```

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
```

**The Result:**

![result-Assignment1-1-jobsheet15](result-Assignment1-1-jobsheet15.png)

### 1.2. Assignment 2 : Work Hours Summary for Several Employees

# Employee Working Hours Summary

The HR department wants to summarize the working hours of several employees over 5 working days. The number of employees is set at the start of the program (entered first, not added one by one).

## Requirements

1. Create a program named `Employee_<AttendanceNo>.java` with the following requirements.

2. Enter the number of employees, then for each employee enter the name and the working hours for Day 1 to Day 5. Store all the data in a two-dimensional array of size `[numberOfEmployees][5]`.

3. Working hours must be between 0 and 12. If the input is invalid, display:

   `Invalid hours, please try again!`

   Then ask for the hours of the same day again until they are valid.

4. For each employee, display:
   - The total working hours.
   - The maximum hours worked in a single day.
   - The status:
   - `OVERTIME` if the total working hours > 40.
   - `NO OVERTIME` otherwise.

5. After all employees have been processed, display:
   - The total working hours of all employees for each day.
   - The day with the highest total working hours.

6. Create two functions:
   - `findMaxHours()` takes the working hours array of one employee and returns the maximum hours worked in a single day.
   - `determineOvertimeStatus()` takes the total working hours and returns the status `OVERTIME` or `NO OVERTIME`.

7. Both functions must be called from `main()` for each employee.

## Example Data

Example contents of a two-dimensional array for 2 employees:

| Row Index | Name | Day 1 | Day 2 | Day 3 | Day 4 | Day 5 |
|:---:|---|:---:|:---:|:---:|:---:|:---:|
| 0 | Sari | 8 | 9 | 10 | 8 | 9 |
| 1 | Joko | 7 | 8 | 8 | 6 | 8 |

## Example Calculation

| Employee | Total Hours | Maximum Hours | Status |
|---|---:|---:|---|
| Sari | 44 | 10 | OVERTIME |
| Joko | 37 | 8 | NO OVERTIME |

### Column Totals

| Working Day | Total Hours |
|---|---:|
| Day 1 | 15 |
| Day 2 | 17 |
| Day 3 | 18 |
| Day 4 | 14 |
| Day 5 | 17 |

**Result:** Day 3 has the highest total working hours, with 18 hours.

**The code:**

```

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
```

**The Result:**

![result-Assignment2-1-jobsheet15](result-Assignment2-1-jobsheet15.png)

![result-Assignment2-2-jobsheet15](result-Assignment2-2-jobsheet15.png)

### 1.3. Assignment 3 : Student Grade Summary Using Functions

A lecturer wants to summarize the final grades of the students in one class. The number ofstudents is not fixed in advance; after each student, the program asks “Add another student?(y/n):”.

Create a program named StudentGrade<AttendanceNo>.java with the following requirements.

- Create a program named StudentGrade<AttendanceNo>
- java with the following requirements.
- Enter the name, the Quiz, Midterm, and Final Exam scores, and 5 Assignment scores (0–100,ask again if invalid) for each student.
- Calculate the Final Grade (FG) = 35% Quiz + 15% Midterm + 30% Final Exam + 20% averageAssignment, then determine the status PASS if FG > 50, otherwise FAIL.
- Split the steps above into two functions. The function calculateFinalGrade takes the Quiz,Midterm, Final Exam, and average Assignment scores, then returns the FG. The functiondetermineStatus takes the FG, then returns the status. Both functions are called from main.• At the end of the program, display the number of students, the number who passed, and thenumber who failed.

**The code:**

```

import java.util.Scanner;

public class StudentGrade07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalStudents = 0;
        int passedCount = 0;
        int failedCount = 0;
        String answer;

        do {
            System.out.println("\n--- Student #" + (totalStudents + 1) + " ---");

            System.out.print("Enter student name: ");
            String name = sc.next();

            System.out.print("Enter Quiz score: ");
            double quiz = sc.nextDouble();

            while (quiz < 0 || quiz > 100) {
                System.out.println("Invalid score, please try again!");
                System.out.print("Enter Quiz score: ");
                quiz = sc.nextDouble();
            }

            System.out.print("Enter Midterm score: ");
            double midterm = sc.nextDouble();

            while (midterm < 0 || midterm > 100) {
                System.out.println("Invalid score, please try again!");
                System.out.print("Enter Midterm score: ");
                midterm = sc.nextDouble();
            }

            System.out.print("Enter Final Exam score: ");
            double finalExam = sc.nextDouble();

            while (finalExam < 0 || finalExam > 100) {
                System.out.println("Invalid score, please try again!");
                System.out.print("Enter Final Exam score: ");
                finalExam = sc.nextDouble();
            }

            double totalAssignment = 0;

            for (int i = 0; i < 5; i++) {
                System.out.print("Enter Assignment #" + (i + 1) + " score: ");
                double assignment = sc.nextDouble();

                while (assignment < 0 || assignment > 100) {
                    System.out.println("Invalid score, please try again!");
                    System.out.print("Enter Assignment #" + (i + 1) + " score: ");
                    assignment = sc.nextDouble();
                }

                totalAssignment += assignment;
            }

            double averageAssignment = totalAssignment / 5;

            double finalGrade = calculateFinalGrade(
                quiz, midterm, finalExam, averageAssignment
            );

            String status = determineStatus(finalGrade);

            System.out.println("\n--- Student Result ---");
            System.out.println("Name: " + name);
            System.out.println("Average Assignment: " + averageAssignment);
            System.out.println("Final Grade: " + finalGrade);
            System.out.println("Status: " + status);

            totalStudents++;

            if (status.equals("PASS")) {
                passedCount++;
            } else {
                failedCount++;
            }

            System.out.print("\nAdd another student? (y/n): ");
            answer = sc.next();

        } while (answer.equalsIgnoreCase("y"));

        System.out.println("\n--- Class Summary ---");
        System.out.println("Total Students: " + totalStudents);
        System.out.println("Students Passed: " + passedCount);
        System.out.println("Students Failed: " + failedCount);
    }

    public static double calculateFinalGrade(double quiz, double midterm,
            double finalExam, double averageAssignment) {

        return (0.35 * quiz) + (0.15 * midterm)
                + (0.30 * finalExam) + (0.20 * averageAssignment);
    }

    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
}
```

**The result:**

![result-Assignment3-1-jobsheet15](result-Assignment3-1-jobsheet15.png)
