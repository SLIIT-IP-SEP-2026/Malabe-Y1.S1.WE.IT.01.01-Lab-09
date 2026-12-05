import java.util.Scanner;

public class IT26102199Lab9Q3{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		int part1 = multiply(3, 4);
        int part2 = multiply(5, 7);
        int sum1 = add(part1, part2);
        int result1 = square(sum1);
		
		int sq1 = square(add(4, 7));
        int sq2 = square(add(8, 3));
        int result2 = add(sq1, sq2);
		
		// \u00B2 is superscript
		System.out.println("Result of (3 * 4 + 5 * 7)\u00B2   : " + result1);
        System.out.println("Result of (4 + 7)\u00B2 + (8 + 3)\u00B2 : " + result2);
	}
	
	public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int square(int a) {
        return a * a;
    }
}