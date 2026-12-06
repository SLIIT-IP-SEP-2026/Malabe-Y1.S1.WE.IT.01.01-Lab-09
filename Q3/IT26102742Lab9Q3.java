public class IT26102742Lab9Q3{
	public static void main(String[] args){
		int sum1 = (int)square(add(multiply(3,4),multiply(5,7)));
		int sum2 = add((int)square(add(4,7)),(int)square(add(8,3)));
		System.out.println("Result of  (3 * 4 + 5 * 7)\u00B2 : "+ sum1);
		System.out.println("Result of  (4 + 7)\u00B2 + (8 + 3)\u00B2 : "+ sum2);
	}
	public static int add(int num1,int num2){
	    return num1 + num2;
	}
	public static int multiply(int num1,int num2){
		return num1*num2;
	}
	public static double square(double num){
		return Math.pow(num,2);
	}
}