package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Ask for number of students and number of subjects
        int studentCount = readPositiveInt(scanner, "Enter number of students: ");
        int subjectCount = readPositiveInt(scanner, "Enter number of subjects: ");

        // Declare arrays sized dynamically from user input
        String[] subjects = new String[subjectCount];
        String[] students = new String[studentCount];
        double[][] grades = new double[studentCount][subjectCount];
        double[] averages = new double[studentCount];

        // 2. Ask for and store each subject name
        System.out.println("\nEnter subject names:");
        for (int s = 0; s < subjectCount; s++) {
            System.out.print("Subject " + (s + 1) + ": ");
            subjects[s] = scanner.nextLine().trim();
        }

        // 3 & 4. For each student, store name and grades in row i, column j
        for (int i = 0; i < studentCount; i++) {
            System.out.print("\nName of Student " + (i + 1) + ": ");
            students[i] = scanner.nextLine().trim();

            System.out.println("Enter grades for each subject:");
            double rowSum = 0.0;

            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjects[j] + ": ");
                grades[i][j] = readDouble(scanner);
                rowSum += grades[i][j];
            }

            // 5. Calculate average using only this student's row
            averages[i] = rowSum / subjectCount;
        }

        // 6. Display Grades Report table with borders (stretch goal)
        System.out.println("\nGrades Report");
        printTable(students, subjects, grades, averages);

        scanner.close();
    }

    private static void printTable(String[] students, String[] subjects, double[][] grades, double[] averages) {
        int studentColWidth = Math.max("Student".length(), maxStringLength(students)) + 2;
        int avgColWidth = Math.max("Average".length(), 6) + 2; // e.g., "100.00" is 6 chars

        int[] subjectColWidths = new int[subjects.length];
        for (int j = 0; j < subjects.length; j++) {
            int maxGradeLen = 0;
            for (int i = 0; i < students.length; i++) {
                String formattedGrade = formatGrade(grades[i][j]);
                if (formattedGrade.length() > maxGradeLen) {
                    maxGradeLen = formattedGrade.length();
                }
            }
            subjectColWidths[j] = Math.max(subjects[j].length(), maxGradeLen) + 2;
        }

        String border = buildBorder(studentColWidth, subjectColWidths, avgColWidth);

        // Top border & header row
        System.out.println(border);
        System.out.print("| " + padRight("Student", studentColWidth - 2) + " |");
        for (int j = 0; j < subjects.length; j++) {
            System.out.print(" " + padRight(subjects[j], subjectColWidths[j] - 2) + " |");
        }
        System.out.println(" " + padRight("Average", avgColWidth - 2) + " |");
        System.out.println(border);

        // Data rows
        for (int i = 0; i < students.length; i++) {
            System.out.print("| " + padRight(students[i], studentColWidth - 2) + " |");
            for (int j = 0; j < subjects.length; j++) {
                System.out.print(" " + padRight(formatGrade(grades[i][j]), subjectColWidths[j] - 2) + " |");
            }
            System.out.println(" " + padRight(String.format("%.2f", averages[i]), avgColWidth - 2) + " |");
        }

        // Bottom border
        System.out.println(border);
    }

    private static String buildBorder(int studentColWidth, int[] subjectColWidths, int avgColWidth) {
        StringBuilder sb = new StringBuilder();
        sb.append("+").append("-".repeat(studentColWidth)).append("+");
        for (int width : subjectColWidths) {
            sb.append("-".repeat(width)).append("+");
        }
        sb.append("-".repeat(avgColWidth)).append("+");
        return sb.toString();
    }

    private static String formatGrade(double value) {
        if (value == Math.rint(value)) {
            return String.valueOf((long) value);
        }
        return String.format("%.2f", value);
    }

    private static String padRight(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        return text + " ".repeat(width - text.length());
    }

    private static int maxStringLength(String[] values) {
        int max = 0;
        for (String v : values) {
            if (v != null && v.length() > max) {
                max = v.length();
            }
        }
        return max;
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(line);
                if (val > 0) {
                    return val;
                }
                System.out.println("Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid grade. Enter a numeric value: ");
            }
        }
    }
}