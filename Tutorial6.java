import java.util.Random;
import java.util.HashSet;

public class Tutorial6 {

    public static void main(String[] args) {
        System.out.println("=== TUTORIAL 6: JAVA METHODS ===");

        // Testing Question 1
        System.out.println("\n=== Question 1 ===\n");
        System.out.println("Q1(a) Max of (10, 25, 15): " + maxOfThree(10, 25, 15));
        System.out.println("Q1(b) Is 49 a square number? " + isSquareNumber(49));
        System.out.println("Q1(c) Combination C(5, 2): " + combination(5, 2));
        System.out.println("Q1(d) Is 12 a pentagonal number? " + isPentagonal(12));

        System.out.print("Q1(e) String stats for 'Java123': ");
        countLettersAndDigits("Java123");

        int[] randArr = new int[10];
        generate10Numbers(randArr);
        System.out.print("Q1(f) Generated 10 random numbers: ");
        for (int num : randArr) System.out.print(num + " ");
        System.out.println();

        double[] circleRes = new double[2];
        getCircleMetrics(5.0, circleRes);
        System.out.printf("Q1(g) Circle (r=5.0) -> Area: %.2f, Circumference: %.2f\n", circleRes[0], circleRes[1]);

        System.out.print("Q1(h) First random number (0-10) generated twice: ");
        int duplicate = firstDuplicateRandom();
        System.out.println("-> Duplicate found: " + duplicate);

        // Testing Question 2
        System.out.print("\n=== Question 2 ===\n");
        displayDescending(12.5, 45.1, 7.8);
    }


    // =========================================================================
    // QUESTION 1: Write statements for each of the following
    // =========================================================================

    // a. Define a static method that returns the maximum number from 3 integer parameters.[cite: 2]
    public static int maxOfThree(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    // b. Define a static method that determines whether the given integer is a square number.[cite: 2]
    public static boolean isSquareNumber(int n) {
        if (n < 0) return false;
        int sqrt = (int) Math.sqrt(n);
        return sqrt * sqrt == n;
    }

    // c. Define a static method that is used to compute combination function C(n,k).[cite: 2]
    public static long factorial(int num) {
        long fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    public static long combination(int n, int k) {
        if (k < 0 || k > n) return 0;
        return factorial(n) / (factorial(k) * factorial(n - k));
    }

    // d. Define a static method that is used to determine whether the parameter is a pentagonal number.[cite: 2]
    public static boolean isPentagonal(int n) {
        if (n < 1) return false;
        double discriminant = 1 + 24.0 * n;
        double sqrtVal = Math.sqrt(discriminant);
        if (sqrtVal % 1 != 0) return false;
        double m = (1 + sqrtVal) / 6.0;
        return m == (int) m && m > 0;
    }

    // e. Define a static method that displays the number of letters and the number of digits of a String parameter.[cite: 2]
    public static void countLettersAndDigits(String str) {
        int letters = 0, digits = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) letters++;
            else if (Character.isDigit(ch)) digits++;
        }
        System.out.println("Number of letters: " + letters + ", Number of digits: " + digits);
    }

    // f. Define a static void method that generates 10 random numbers within 0 to 100 to the method's parameter.[cite: 2]
    public static void generate10Numbers(int[] arr) {
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(101);
        }
    }

    // g. Define a static void method that returns the area and the circumference of a circle given the argument is radius.[cite: 2]
    public static void getCircleMetrics(double radius, double[] results) {
        results[0] = Math.PI * radius * radius; // Area[cite: 2]
        results[1] = 2 * Math.PI * radius;      // Circumference[cite: 2]
    }

    // h. Define a static method that generates random numbers within 0 - 10 and returns the first duplicate.[cite: 2]
    public static int firstDuplicateRandom() {
        Random random = new Random();
        boolean[] seen = new boolean[11]; // Checklist for numbers 0 to 10
        
        System.out.print("[Sequence: ");
        while (true) {
            int num = random.nextInt(11);
            System.out.print(num + " ");
            
            if (seen[num]) {
                System.out.print("] ");
                return num;
            }
            seen[num] = true;
        }
    }



    // =========================================================================
    // QUESTION 2: Write a program that consists of a method that can display three numbers in decreasing order
    // =========================================================================

    public static void displayDescending(double a, double b, double c) {
        double temp;
        if (a < b) { temp = a; a = b; b = temp; }
        if (a < c) { temp = a; a = c; c = temp; }
        if (b < c) { temp = b; b = c; c = temp; }
        System.out.println("\nNumbers in decreasing order: " + a + ", " + b + ", " + c);
    }
}