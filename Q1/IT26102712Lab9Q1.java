import java.util.Scanner;
public class IT26102712Lab9Q1{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.print("Enter value a: ");
		double a=input.nextDouble();
		System.out.print("Enter value b: ");
		double b=input.nextDouble();
		System.out.print("Enter value c: ");
		double c=input.nextDouble();
	double root1=((-b)+(Math.sqrt((Math.pow(b,2))-(4*a*c))))/(2*a);
	double root2=((-b)-(Math.sqrt((Math.pow(b,2))-(4*a*c))))/(2*a);
	System.out.println();
		if(root1==root2){
			System.out.println("Roots are real and equal :");
			System.out.println("Root 1: "+root1);
			System.out.println("Root 1: "+root2);
		}else if(root1!=root2){
			System.out.println("Roots are real and different :");
			System.out.println("Root 1: "+root1);
			System.out.println("Root 1: "+root2);
		}
	}
}