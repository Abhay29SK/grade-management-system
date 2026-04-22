# 📊 Grade Management System

## 📌 Overview

The **Grade Management System** is a console-based Java application that manages student marks for multiple subjects.
It allows users to add student data, calculate averages, assign grades, and generate performance reports.

This project is developed as part of an internship to demonstrate understanding of **Java fundamentals, control flow, arrays, and basic object-oriented programming (OOP)**.

---

## 🎯 Features

* Add student marks for 5 subjects
* View all student records in tabular format
* Calculate average marks and grades
* Identify top-performing students
* Generate performance reports including:

  * Subject-wise averages
  * Top performers
  * Grade distribution
* Input validation using exception handling
* Menu-driven console interface

---

## 🛠️ Technologies Used

* Java (JDK 21)
* IntelliJ IDEA
* Arrays and ArrayList
* Basic OOP principles

---

## 📁 Project Structure

```id="p3c7r9"
com.student
 ├── GradeManagementSystem.java
 ├── StudentGrade.java
 ├── GradeCalculator.java
 └── ReportGenerator.java
```

---

## ▶️ How to Run

1. Open the project in IntelliJ IDEA
2. Ensure JDK 21 is configured
3. Run:

```
GradeManagementSystem.java
```

---

## 📊 Sample Output

```id="j0f3q1"
=== GRADE MANAGEMENT SYSTEM ===
1. Add Student Marks
2. View All Students
3. Calculate Averages
4. Find Top Performers
5. Generate Report
6. Exit
Enter your choice: 1

=== ADD STUDENT MARKS ===
Enter Student Name: Akshay

Enter marks for 5 subjects (out of 100):
Mathematics: 60
Science: 90
English: 70
History: 55
Computer: 8
✅ Student marks added successfully!

=== GRADE MANAGEMENT SYSTEM ===
Enter your choice: 1

=== ADD STUDENT MARKS ===
Enter Student Name: aniket

Enter marks for 5 subjects (out of 100):
Mathematics: 95
Science: 75
English: 85
History: 95
Computer: 85
✅ Student marks added successfully!

=== GRADE MANAGEMENT SYSTEM ===
Enter your choice: 2

=== ALL STUDENTS ===
Student Name         Math         Science      English      History      Computer     Average     
----------------------------------------------------------------------------------------------------
Akshay               60.00        90.00        70.00        55.00        8.00         56.60       
aniket               95.00        75.00        85.00        95.00        85.00        87.00       

=== STUDENT AVERAGES ===
Akshay               : Average = 56.60, Grade = D
aniket               : Average = 87.00, Grade = A

🏆 TOP PERFORMERS:
1. aniket - Average: 87.00
2. Akshay - Average: 56.60

=== PERFORMANCE REPORT ===
Total Students: 2

📊 SUBJECT AVERAGES:
• Mathematics: 77.50
• Science: 82.50
• English: 77.50
• History: 75.00
• Computer: 46.50

🏆 TOP PERFORMERS:
1. aniket - Average: 87.00
2. Akshay - Average: 56.60

📈 GRADE DISTRIBUTION:
• A Grade: 1 students
• B Grade: 0 students
• C Grade: 0 students
• D Grade: 1 students
• F Grade: 0 students
```

---

## 🧠 Concepts Used

* Loops (`for`, `while`)
* Conditional statements (`if-else`)
* Arrays and ArrayList
* Methods and modular design
* Exception handling (`try-catch`)
* Basic sorting using loops

---

## ⚠️ Limitations

* Data is stored in memory only
* Console-based interface
* Fixed number of subjects (5)

---

