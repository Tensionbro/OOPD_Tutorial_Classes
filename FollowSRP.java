package Week5_Tutorial;

//=================================
//CLASS 1: Student
//Responsibility: Store student information
//=================================

class Student {

 String name;
 int marks;

 Student(String name, int marks) {

     this.name = name;
     this.marks = marks;
 }
}


//=================================
//CLASS 2: MarksCalculator
//Responsibility: Calculate student grades
//=================================

class MarksCalculator {

 void calculateGrade(Student student) {

     if (student.marks >= 80) {

         System.out.println("Grade: A");

     } else if (student.marks >= 60) {

         System.out.println("Grade: B");

     } else if (student.marks >= 40) {

         System.out.println("Grade: C");

     } else {

         System.out.println("Grade: Fail");
     }
 }
}


//=================================
//CLASS 3: ReportGenerator
//Responsibility: Generate student reports
//=================================

class ReportGenerator {

 void generateReport(Student student) {

     System.out.println("Student Report");

     System.out.println("Name: " + student.name);

     System.out.println("Marks: " + student.marks);
 }
}


//=================================
//CLASS 4: DatabaseManager
//Responsibility: Save student information
//=================================

class DatabaseManager {

 void saveToDatabase(Student student) {

     System.out.println(
         "Student information saved to database."
     );
 }
}


//=================================
//MAIN CLASS
//=================================

public class FollowSRP {

 public static void main(String[] args) {

     // Create student object
     Student s1 = new Student("Rahul", 85);

     // Create other objects
     MarksCalculator calculator = new MarksCalculator();

     ReportGenerator report = new ReportGenerator();

     DatabaseManager database = new DatabaseManager();

     // Perform different responsibilities
     calculator.calculateGrade(s1);

     report.generateReport(s1);

     database.saveToDatabase(s1);
 }
}