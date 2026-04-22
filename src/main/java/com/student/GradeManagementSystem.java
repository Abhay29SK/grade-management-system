package com.student;

import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<StudentGrade> students = new ArrayList<>();

    static String[] subjects = {
            "Mathematics", "Science", "English", "History", "Computer"
    };

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = getInt();

            if (choice == 1) addStudent();
            else if (choice == 2) viewStudents();
            else if (choice == 3) showAverages();
            else if (choice == 4) topPerformers();
            else if (choice == 5) ReportGenerator.generateReport(students);
            else if (choice == 6) return;
            else System.out.println("Invalid choice!");
        }
    }

    static void addStudent() {

        System.out.println("\n=== ADD STUDENT MARKS ===");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double[] marks = new double[5];

        System.out.println("\nEnter marks for 5 subjects (out of 100):");

        for (int i = 0; i < 5; i++) {
            System.out.print(subjects[i] + ": ");
            marks[i] = getMark();
        }

        students.add(new StudentGrade(name, marks));
        System.out.println("✅ Student marks added successfully!");
    }

    static void viewStudents() {

        System.out.println("\n=== ALL STUDENTS ===");

        if (students.size() == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-20s %-12s %-12s %-12s %-12s %-12s %-12s\n",
                "Student Name", "Math", "Science", "English", "History", "Computer", "Average");

        System.out.println("-".repeat(100));

        for (int i = 0; i < students.size(); i++) {

            double[] m = students.get(i).getMarks();
            double avg = GradeCalculator.calculateAverage(m);

            System.out.printf("%-20s %-12.2f %-12.2f %-12.2f %-12.2f %-12.2f %-12.2f\n",
                    students.get(i).getName(),
                    m[0], m[1], m[2], m[3], m[4],
                    avg);
        }
    }

    static void showAverages() {

        System.out.println("\n=== STUDENT AVERAGES ===");

        for (int i = 0; i < students.size(); i++) {

            double avg = GradeCalculator.calculateAverage(students.get(i).getMarks());
            String grade = GradeCalculator.getGrade(avg);

            System.out.printf("%-20s : Average = %.2f, Grade = %s\n",
                    students.get(i).getName(), avg, grade);
        }
    }

    static void topPerformers() {

        System.out.println("\n🏆 TOP PERFORMERS:");

        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {

                double avg1 = GradeCalculator.calculateAverage(students.get(i).getMarks());
                double avg2 = GradeCalculator.calculateAverage(students.get(j).getMarks());

                if (avg2 > avg1) {
                    StudentGrade temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }

        for (int i = 0; i < students.size(); i++) {
            double avg = GradeCalculator.calculateAverage(students.get(i).getMarks());
            System.out.printf("%d. %s - Average: %.2f\n",
                    i + 1,
                    students.get(i).getName(),
                    avg);
        }
    }

    static int getInt() {
        while (true) {
            try {
                int x = sc.nextInt();
                sc.nextLine();
                return x;
            } catch (Exception e) {
                System.out.print("Enter valid number: ");
                sc.nextLine();
            }
        }
    }

    static double getMark() {
        while (true) {
            try {
                double m = sc.nextDouble();
                sc.nextLine();
                if (m >= 0 && m <= 100) return m;
                else System.out.print("0-100 only: ");
            } catch (Exception e) {
                System.out.print("Invalid input: ");
                sc.nextLine();
            }
        }
    }
}