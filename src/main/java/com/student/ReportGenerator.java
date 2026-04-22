package com.student;

import java.util.ArrayList;

public class ReportGenerator {

    public static void generateReport(ArrayList<StudentGrade> students) {

        if (students.size() == 0) {
            System.out.println("No data available!");
            return;
        }

        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + students.size());

        double[] subjectTotal = new double[5];

        int a = 0, b = 0, c = 0, d = 0, f = 0;

        // Calculate totals + grades
        for (int i = 0; i < students.size(); i++) {

            double[] marks = students.get(i).getMarks();

            for (int j = 0; j < 5; j++) {
                subjectTotal[j] += marks[j];
            }

            double avg = GradeCalculator.calculateAverage(marks);
            String grade = GradeCalculator.getGrade(avg);

            if (grade.equals("A") || grade.equals("A+")) a++;
            else if (grade.equals("B")) b++;
            else if (grade.equals("C")) c++;
            else if (grade.equals("D")) d++;
            else f++;
        }

        String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};

        // SUBJECT AVERAGES
        System.out.println("\n📊 SUBJECT AVERAGES:");
        for (int i = 0; i < 5; i++) {
            System.out.printf("• %s: %.2f\n",
                    subjects[i],
                    subjectTotal[i] / students.size());
        }

        // SORT (simple bubble sort)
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

        // TOP PERFORMERS
        System.out.println("\n🏆 TOP PERFORMERS:");
        for (int i = 0; i < students.size(); i++) {
            double avg = GradeCalculator.calculateAverage(students.get(i).getMarks());
            System.out.printf("%d. %s - Average: %.2f\n",
                    i + 1,
                    students.get(i).getName(),
                    avg);
        }

        // GRADE DISTRIBUTION
        System.out.println("\n📈 GRADE DISTRIBUTION:");
        System.out.println("• A Grade: " + a + " students");
        System.out.println("• B Grade: " + b + " students");
        System.out.println("• C Grade: " + c + " students");
        System.out.println("• D Grade: " + d + " students");
        System.out.println("• F Grade: " + f + " students");
    }
}