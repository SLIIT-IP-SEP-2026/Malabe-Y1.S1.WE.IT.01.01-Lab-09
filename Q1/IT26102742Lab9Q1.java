import java.util.Scanner;
public class IT26102742Lab9Q1{
	public static void main(String[] args){
		double a;
		double b;
		double c;
		double x1;
		double x2;
		double disc;
		double bSqr;
		double discSqrt;
		Scanner input = new Scanner(System.in);
		System.out.print("Enter value a: ");
		a = input.nextDouble();
		System.out.print("Enter value b: ");
		b = input.nextDouble();
		System.out.print("Enter value c: ");
		c = input.nextDouble();
		bSqr = Math.pow(b,2);
		disc = bSqr - 4*a*c;
		discSqrt = Math.sqrt(disc);
		x1 = (-b + discSqrt)/2*a;
		x2 = (-b - discSqrt)/2*a;
		if (disc>0){
			System.out.println("Roots are real and different :");
			System.out.println("Root 1: "+x1);
			System.out.println("Root 2: "+x2);
		}
		else if(disc<0){
			System.out.println("Roots are imaginary :");
		}
		else{
			System.out.println("Roots are real and same :");
			System.out.println("Root 1: "+x1);
			System.out.println("Root 2: "+x2);
		}
	}
}