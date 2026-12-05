import java.util.Scanner;

public class IT26102413Lab9Q4 {
	
    public static double calcFinalMark(double assignmentMark, double examMark) {
        return assignmentMark * 0.30 + examMark * 0.70;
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
		
        System.out.printf("%-10s %.2f\t%c\n", name, finalMark, grade);
    }

    public static void main(String[] args) {
		
        Scanner input = new Scanner(System.in);

        System.out.println("Name\tFinal Mark\tGrade");

        for (int i = 1; i <= 5; i++) {
			
            System.out.print("\nEnter Name of Student " + i + ": ");
            String name = input.next();
			
            System.out.print("Enter Assignment Mark (out of 100): ");
            double assignmentMark = input.nextDouble();
			
            System.out.print("Enter Exam Paper Mark (out of 100): ");
            double examMark = input.nextDouble();

            double finalMark = calcFinalMark(assignmentMark, examMark);
            char grade = findGrades(finalMark);
            printDetails(name, finalMark, grade);
        }

        input.close();
    }
}