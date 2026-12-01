public class IT26102712Lab9Q3{
	public static void main(String[] args){
		int ans1=square(add(multiply(3,4),multiply(5,7)));
		int ans2=add((square(add(4,7))),(square(add(8,3))));
		
		System.out.println("Result of (3*4+5*7)^2\t\t:"+ans1);
		System.out.println("Result of (4+7)^2+(8+3)^2\t:"+ans2);
	}
	public static int add(int num1,int num2){
		return num1+num2;
	}
	public static int multiply(int num3,int num4){
		return num3*num4;
	}
	public static int square(int num5){
		return num5*num5;
	}
}