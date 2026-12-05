 import java.util.Scanner;

public class IT26102491Lab9Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Prompt and read inputs
        System.out.print("Enter value a: ");
        double a = input.nextDouble();

        System.out.print("Enter value b: ");
        double b = input.nextDouble();

        System.out.print("Enter value c: ");
        double c = input.nextDouble();

        //Calculate the discriminant using Math.pow()
        double discriminant = Math.pow(b, 2) - (4 * a * c);

        System.out.println(); // Blank line to match expected output

        // Check discriminant condition and calculate roots using Math.sqrt()
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);

            System.out.println("Roots are real and different :");
            System.out.printf("Root 1: %.2f%n", root1);
            System.out.printf("Root 2: %.2f%n", root2);
        
		} else if (discriminant == 0) {
            double root = -b / (2 * a);

            System.out.println("Roots are real and equal :");
            System.out.printf("Root 1: %.2f%n", root);
            System.out.printf("Root 2: %.2f%n", root);
        } else {
            System.out.println("Roots are complex and different.");
        }

        
    }
}