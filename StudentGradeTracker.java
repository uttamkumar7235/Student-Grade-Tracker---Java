import java.util.*;

class Student {

    String name;
    double marks;
    String grade;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Grade
    private String calculateGrade(double marks) {
        if (marks >= 90)
            return "A";
        else if (marks >= 75)
            return "B";
        else if (marks >= 50)
            return "C";
        else
            return "Fail";
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i=0; i<n; i++) {
            System.out.println("\nStudent " + (i+1));

            System.out.print("Enter name : ");
            String name = sc.nextLine();

            System.out.print("Enter marks : ");
            double marks = sc.nextDouble();
            sc.nextLine();

            students.add(new Student(name, marks));
        }

        double total = 0;
        double highest = students.get(0).marks;
        double lowest = students.get(0).marks;

        for (Student s : students) {
            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
            }
        }

        double average = total/students.size();

        // Summary
        System.out.println("\n===== Student Report =====");

        for (Student s : students) {
            System.out.println("Name: " + s.name + " | " + "Marks: " + s.marks + " | " + "Grade: " + s.grade);
        }
        
        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        System.out.println("========================");

        System.out.println("Students sorted by their marks :");
        

        sc.close();
    }
}