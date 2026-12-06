public class IT26102728Lab9Q3 {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int square(int num) {
        return num * num;
    }

    public static void main(String[] args) {
        // i. (3 * 4 + 5 * 7)^2
        int expr1 = square(add(multiply(3, 4), multiply(5, 7)));

        // ii. (4 + 7)^2 + (8 + 3)^2
        int expr2 = add(square(add(4, 7)), square(add(8, 3)));

        System.out.println("Result of (3 * 4 + 5 * 7)^2  : " + expr1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 : " + expr2);
    }
}