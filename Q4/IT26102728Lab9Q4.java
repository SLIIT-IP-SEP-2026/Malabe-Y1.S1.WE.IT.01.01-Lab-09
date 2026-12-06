import java.util.Scanner;

public class IT26102728Lab9Q4 {

    public static double calcFinalMark(double assignmentMark, double examMark) {
        return (assignmentMark * 0.30) + (examMark * 0.70);
    }

    public static char findGrades(double finalMark) {
        if (finalMark >= 75) {
            return 'A';
        } else if (finalMark >= 60) {
            return 'B';
        } else if (finalMark >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    public static void printDetails(String name, double finalMark, char grade) {
        System.out.printf("%-12s %-12.2f %c%n", name, finalMark, grade);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int STUDENTS = 5;

        String[] names = new String[STUDENTS];
        double[] finalMarks = new double[STUDENTS];
        char[] grades = new char[STUDENTS];

        for (int i = 0; i < STUDENTS; i++) {
            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.next();

            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            double assignment = input.nextDouble();

            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            double exam = input.nextDouble();

            finalMarks[i] = calcFinalMark(assignment, exam);
            grades[i] = findGrades(finalMarks[i]);
            System.out.println();
        }

        System.out.printf("%-12s %-12s %s%n", "Name", "Final Mark", "Grade");
        for (int i = 0; i < STUDENTS; i++) {
            printDetails(names[i], finalMarks[i], grades[i]);
        }

        input.close();
    }
}