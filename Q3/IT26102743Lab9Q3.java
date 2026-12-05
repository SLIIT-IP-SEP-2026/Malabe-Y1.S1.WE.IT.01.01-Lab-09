public class IT26102743Lab9Q3 {

    // Adds two integers and returns the result
    public static int add(int a, int b) {
        return a + b;
    }

    // Multiplies two integers and returns the result
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Squares an integer and returns the result
    public static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        // i. (3 * 4 + 5 * 7)^2
        int part1 = multiply(3, 4);
        int part2 = multiply(5, 7);
        int sum1 = add(part1, part2);
        int result1 = square(sum1);

        // ii. (4 + 7)^2 + (8 + 3)^2
        int sum2A = add(4, 7);
        int sum2B = add(8, 3);
        int sq2A = square(sum2A);
        int sq2B = square(sum2B);
        int result2 = add(sq2A, sq2B);

        System.out.println("Result of (3 * 4 + 5 * 7)\u00b2     : " + result1);
        System.out.println("Result of (4 + 7)\u00b2 + (8 + 3)\u00b2 : " + result2);
    }
}