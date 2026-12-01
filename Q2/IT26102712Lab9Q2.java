import java.util.Scanner;
public class IT26102712Lab9Q2{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		double radius;
		System.out.print("Enter the radius of the circle: ");
		radius=input.nextDouble();
		double area=circleArea(radius);
		System.out.print("The area of the circle with radius "+radius+" is: "+area);
	}
	public static double circleArea(double radius){
		return Math.PI*radius*radius;
	}
}