import java.util.Scanner;

public class IT26102199Lab9Q1{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		Syatem.out.print("Enter value a: ");
		double a = scanner.nextDouble();
		
		Syatem.out.print("Enter value b: ");
		double b = scanner.nextDouble();
		
		System.out.print("Enter value c: ");
        double c = scanner.nextDouble();
		
		double discriminant = Math.pow(b, 2) - 4 * a * c;
		
		if (discriminant > 0){
			double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
			
			System.out.println("Roots are real and different :");
            System.out.println(String.format("Root 1: %.2f", root1));
            System.out.println(String.format("Root 2: %.2f", root2));
			
		} else if (discriminant == 0){
			double root = -b / (2 * a);

            System.out.println("Roots are real and equal :");
            System.out.println(String.format("Root 1: %.2f", root));
            System.out.println(String.format("Root 2: %.2f", root));
		} else{
			double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);

            System.out.println("Roots are complex and different :");
            System.out.println(String.format("Root 1: %.2f + %.2fi", realPart, imaginaryPart));
            System.out.println(String.format("Root 2: %.2f - %.2fi", realPart, imaginaryPart));
		}
		scanner.close();
		
		
	}	
}
