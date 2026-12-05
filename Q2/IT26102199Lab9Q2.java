import java.util.Scanner;

public class IT26102199Lab9Q2{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter the radius of the circle: ");
		double radius = scanner.nextDouble();
		
		System.out.print("The area of the circle with radius " + radius + " is : ");
		System.out.print(circleArea(radius));

	}
	
	public static Double circleArea(double radius){
		return Math.PI * Math.pow(radius, 2);
		
	}
}