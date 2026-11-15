
import java.util.Scanner;
import java.util.Random;

public class Tutorial4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ==========================================
        // QUESTION 1(a)
        // ==========================================

        int n = 1;

        while (n * n * n < 2000) {
            n++;
        }

        System.out.println("Q1(a): Largest integer n = " + (n - 1));


        // ==========================================
        // QUESTION 1(b)
        // ==========================================

        System.out.println("\nQ1(b): Square numbers");

        for (int i = 1; i <= 12; i++) {
            System.out.println(i * i);
        }


        // ==========================================
        // QUESTION 1(c)
        // ==========================================

        System.out.println("\nQ1(c): Random 4-by-5 matrix");

        Random rand = new Random();

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5; j++) {
                int number = rand.nextInt(101);
                System.out.printf("%4d", number);
            }

            System.out.println();
        }


        // ==========================================
        // QUESTION 1(d)
        // ==========================================

        System.out.println("\nQ1(d): Sum of numbers");

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        int sum = 0;

        for (int i = 1; i <= num; i++) {
            sum += i;
        }

        System.out.println("Sum = " + sum);


        // ==========================================
        // QUESTION 1(e)
        // ==========================================

        System.out.println("\nQ1(e): Sum of the series");

        double seriesSum = 0;

        for (int i = 1; i <= 25; i++) {
            seriesSum += (double) i / (26 - i);
        }

        System.out.printf("Sum = %.2f%n", seriesSum);


        // ==========================================
        // QUESTION 2(a)
        // ==========================================

        System.out.println("\nQ2(a): Corrected for loop");

        int total = 0;

        for (int x = 10; x > 0; x--) {
            total += x;
        }

        System.out.println("Sum = " + total);


        // ==========================================
        // QUESTION 2(b)
        // ==========================================

        System.out.println("\nQ2(b): Corrected do-while loop");

        int x = 0;
        int y = 0;

        do {
            x += 2;
            y += x;

            System.out.println(x + " and " + y);

        } while (x < 100);


        // ==========================================
        // QUESTION 2(c)
        // ==========================================

        System.out.println("\nQ2(c): Corrected for loop");

        for (int a = 1, b = 20; a < b; a++, b -= 2) {
            System.out.println(a + " " + b);
        }


        // ==========================================
        // QUESTION 2(d)
        // ==========================================

        System.out.println("\nQ2(d): Corrected while loop");

        int i = 1;

        while (i <= 10) {

            if (i == 10) {
                System.out.println("Program End");
            }

            i++;
        }


        // ==========================================
        // QUESTION 3
        // ==========================================

        System.out.println("\nQ3: Fibonacci sequence");

        int first = 1;
        int second = 1;

        System.out.print(first + " " + second + " ");

        for (int j = 3; j <= 10; j++) {

            int next = first + second;

            System.out.print(next + " ");

            first = second;
            second = next;
        }

        System.out.println();


        // ==========================================
        // QUESTION 4
        // ==========================================

        System.out.println("\nQ4: Reverse a string");

        input.nextLine(); // Clear the previous newline

        System.out.print("Enter a string: ");
        String str = input.nextLine();

        System.out.print("Reversed string: ");

        for (int k = str.length() - 1; k >= 0; k--) {
            System.out.print(str.charAt(k));
        }

        System.out.println();

        input.close();
    }
}
