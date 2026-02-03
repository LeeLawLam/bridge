public class MathUtils {

    // Function to compute gcd of two numbers
    public static int gcd(int a, int b) {
        if (b == 0) {
            return Math.abs(a);
        }
        return gcd(b, a % b);
    }

    // Function to compute lcm of two numbers
    public static int lcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0; // lcm(0, b) is defined as 0
        }
        return Math.abs(a * b) / gcd(a, b);
    }

    public static void main(String[] args) {
        System.out.println("Test 1 (0, 0): " + lcm(0, 0));
        System.out.println("Test 2 (0, 1000): " + lcm(0, 1000));
        System.out.println("Test 3 (1000, 0): " + lcm(1000, 0));
        System.out.println("Test 4 (50000, 50000): " + lcm(50000, 50000));
        System.out.println("Test 5 (2147483647, 1): " + lcm(2147483647, 1));
    }
}