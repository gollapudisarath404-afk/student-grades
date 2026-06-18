import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        double[] grades;
        double average, highest, lowest;

        Student(String name, double[] grades) {
            this.name = name;
            this.grades = grades;
            calculateStats();
        }

        void calculateStats() {
            double sum = 0;
            highest = grades[0];
            lowest = grades[0];
            for (double g : grades) {
                sum += g;
                if (g > highest) highest = g;
                if (g < lowest) lowest = g;
            }
            average = sum / grades.length;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int numStudents = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter number of subjects/grades: ");
            int numGrades = Integer.parseInt(sc.nextLine().trim());

            double[] grades = new double[numGrades];
            for (int j = 0; j < numGrades; j++) {
                System.out.print("Enter grade " + (j + 1) + ": ");
                grades[j] = Double.parseDouble(sc.nextLine().trim());
            }

            students.add(new Student(name, grades));
        }

        printSummary(students);
        sc.close();
    }

    static void printSummary(ArrayList<Student> students) {
        System.out.println("\n===================== SUMMARY REPORT =====================");
        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n",
                "Name", "Average", "Highest", "Lowest", "Grade");
        System.out.println("------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-15s %-10.2f %-10.2f %-10.2f %-10s%n",
                    s.name, s.average, s.highest, s.lowest, letterGrade(s.average));
        }

        System.out.println("============================================================");

        // Class-wide statistics
        double classSum = 0;
        double classHighest = Double.MIN_VALUE;
        double classLowest = Double.MAX_VALUE;

        for (Student s : students) {
            classSum += s.average;
            if (s.highest > classHighest) classHighest = s.highest;
            if (s.lowest < classLowest) classLowest = s.lowest;
        }

        double classAverage = students.isEmpty() ? 0 : classSum / students.size();

        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.printf("Class Highest: %.2f%n", classHighest);
        System.out.printf("Class Lowest: %.2f%n", classLowest);
    }

    static String letterGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }
}