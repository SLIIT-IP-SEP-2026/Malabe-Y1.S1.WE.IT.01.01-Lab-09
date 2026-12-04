import java.util.Scanner;

	public class IT26102060Lab9Q4 {
    public static double calcFinalMark(double a, double e) {
        return a * 0.30 + e * 0.70;
    }

    public static char findGrades(double m) {
        if (m >= 75) return 'A';
        if (m >= 60) return 'B';
        if (m >= 50) return 'C';
        return 'F';
    }

    public static void printDetails(String n, double m, char g) {
        System.out.printf("%-15s %-15.2f %c\n", n, m, g);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = new String[5];
        double[] marks = new double[5];
        char[] grades = new char[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.next();
            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            double a = input.nextDouble();
            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            double e = input.nextDouble();

            marks[i] = calcFinalMark(a, e);
            grades[i] = findGrades(marks[i]);
            System.out.println();
        }

        System.out.printf("%-15s %-15s %s\n", "Name", "Final Mark", "Grade");
        for (int i = 0; i < 5; i++) {
            printDetails(names[i], marks[i], grades[i]);
        }
        input.close();
    }
}