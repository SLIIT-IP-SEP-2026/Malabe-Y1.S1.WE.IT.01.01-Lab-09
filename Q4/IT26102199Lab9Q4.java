import java.util.Scanner;

public class IT26102199Lab9Q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		
		
		String[] names = new String[5];
        double[] finalMarks = new double[5];
        char[] grades = new char[5];

        // Input loop for 5 students
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = scanner.next();

            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            double assignmentMark = scanner.nextDouble();

            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            double examMark = scanner.nextDouble();

            
            finalMarks[i] = calcFinalMark(assignmentMark, examMark);
            grades[i] = findGrades(finalMarks[i]);

            System.out.println();
        }

        // table header
        System.out.println(String.format("%-15s %-15s %s", "Name", "Final Mark", "Grade"));

        for (int i = 0; i < 5; i++) {
            printDetails(names[i], finalMarks[i], grades[i]);
        }

        scanner.close();
    }

    // final mark
    public static double calcFinalMark(double assignmentMark, double examMark) {
        return (assignmentMark * 0.30) + (examMark * 0.70);
    }

    // Return grade based on final mark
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
	// column alignment and decimal places | String.format("%-15s %-15.2f %c"
    public static void printDetails(String name, double finalMark, char grade) {
        System.out.println(String.format("%-15s %-15.2f %c", name, finalMark, grade));
    }

}