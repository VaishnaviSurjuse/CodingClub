import java.util.Scanner;

public class GCD_LCM {
    
    // Function to find GCD using Euclid's Algorithm
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;  // Remainder
            a = temp;   // Update a
        }
        return a;
    }

    // Function to find LCM using relation: a * b = gcd(a, b) * lcm(a, b)
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Compute GCD and LCM
        int gcdValue = gcd(num1, num2);
        int lcmValue = lcm(num1, num2);

        // Output
        System.out.println("GCD of " + num1 + " and " + num2 + " = " + gcdValue);
        System.out.println("LCM of " + num1 + " and " + num2 + " = " + lcmValue);

        sc.close();
    }
}
