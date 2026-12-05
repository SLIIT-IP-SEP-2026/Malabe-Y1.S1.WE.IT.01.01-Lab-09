import java.util.Scanner;

public class IT26102719Lab9Q4 {

    // Method to calculate final mark
    public static double calcFinalMark(double assignmentMark, double examMark) {
        return (assignmentMark * 0.30) + (examMark * 0.70);
    }

    // Method to find grade
    public static String findGrades(double finalMark) {

        if (finalMark >= 75) {
            return "A";
        } else if (finalMark >= 60) {
            return "B";
        } else if (finalMark >= 50) {
            return "C";
        } else {
            return "F";
        }
    }

    // Method to print student details
    public static void printDetails(String name, double finalMark, String grade) {
        System.out.printf("%-15s %-15.2f %-10s\n",
                name, finalMark, grade);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        double[] finalMarks = new double[5];
        String[] grades = new String[5];

        // Input details for 5 students
        for (int i = 0; i < 5; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            names[i] = input.nextLine();

            System.out.print("Enter Assignment Mark: ");
            double assignmentMark = input.nextDouble();

            System.out.print("Enter Exam Mark: ");
            double examMark = input.nextDouble();
            input.nextLine(); // clear buffer

            finalMarks[i] = calcFinalMark(assignmentMark, examMark);
            grades[i] = findGrades(finalMarks[i]);
        }

        // Display Results
        System.out.println("\n-------------------------------------------");
        System.out.printf("%-15s %-15s %-10s\n",
                "Name", "Final Mark", "Grade");
        System.out.println("-------------------------------------------");

        for (int i = 0; i < 5; i++) {
            printDetails(names[i], finalMarks[i], grades[i]);
        }

        input.close();
    }
}