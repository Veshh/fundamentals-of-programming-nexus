import java.util.Random;
import java.util.Arrays;

public class Tutorial5 {
    public static void main(String[] args) {
        
        System.out.println("=== QUESTION 1 ===");
        // a. Declare an array that used to store 12 floating point numbers.
        double[] numbers = new double[12];
        System.out.println("a. Array 'numbers' declared with size: " + numbers.length);

        // b. Initialize an array that used to store the value of A to E.
        char[] letters = {'A', 'B', 'C', 'D', 'E'};
        System.out.println("b. Letters array: " + Arrays.toString(letters));

        // c. Declare an array that used to store 100 students name.
        String[] students = new String[100];
        System.out.println("c. Array 'students' declared with capacity: " + students.length);

        // d. Declare an array for a table with 6 rows 2 columns that used to store integer value.
        int[][] table = new int[6][2];
        System.out.println("d. 2D array 'table' declared with rows: " + table.length + ", cols: " + table[0].length);

        // e. Initialize a 2D array with the specified values
        int[][] matrix = {
            {6, 9},
            {2, 5},
            {4, 6}
        };
        System.out.println("e. Initial matrix:");
        printMatrix(matrix);

        // f. Modify the value of the matrix array
        matrix[1][1] = 4;
        matrix[2][0] = 3;
        matrix[2][1] = 7;
        System.out.println("f. Modified matrix:");
        printMatrix(matrix);

        // g. Display all the values of an array name contact in separate lines.
        String[] contact = {"Alice", "Bob", "Charlie"};
        System.out.println("g. Contact array elements:");
        for (int k = 0; k < contact.length; k++) {
            System.out.println("    " + contact[k]);
        }
        System.out.println();


        System.out.println("=== QUESTION 2 ===");
        // a. Corrected code for String array initialization
        String[] code = {"AAA", "AAB", "AAC", "AAD"};
        System.out.println("a. Corrected code array: " + Arrays.toString(code));

        // b. Corrected loop condition and sum logic
        int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int sum = 0;
        for (int k = 0; k < num.length; k++) {
            sum += num[k];
        }
        System.out.println("b. Corrected loop sum result: " + sum);

        // c. Corrected 2D array column allocation
        int[][] t = new int[3][3];
        t[1][2] = 5;
        System.out.println("c. Corrected 2D array element t[1][2] = " + t[1][2]);

        // d. Corrected index out of bounds issue
        int idx = 4;
        int[] score = new int[5];
        score[1] = 78;
        score[idx] = 100;
        System.out.println("d. Corrected score array: " + Arrays.toString(score));
        System.out.println();


        System.out.println("=== QUESTION 3 ===");
        int[] marks = new int[5];
        int i3 = 0, j3 = 1;
        marks[i3] = 12;
        marks[j3] = marks[i3] + 19;
        marks[j3 - 1] = marks[j3] * marks[j3];
        marks[j3 * 3] = marks[i3 + 1];
        marks[++j3] = marks[i3] % 5;
        marks[2 * j3] = marks[j3 - 1];
        System.out.println("Final 'marks' array elements:");
        for (int k = 0; k < marks.length; k++) {
            System.out.println("    marks[" + k + "] = " + marks[k]);
        }
        System.out.println();


        System.out.println("=== QUESTION 4 ===");
        String[] sentence = {"the", "quick", "brown", "the", "fox"};
        int wordCount = 0;
        for (int k = 0; k < sentence.length; k++) {
            if (sentence[k] != null && sentence[k].equals("the")) {
                wordCount++;
            }
        }
        System.out.println("Sentence: " + Arrays.toString(sentence));
        System.out.println("Occurrences of 'the': " + wordCount);
        System.out.println();


        System.out.println("=== QUESTION 5 ===");
        System.out.println("Sentence elements and words reversed:");
        for (int k = sentence.length - 1; k >= 0; k--) {
            if (sentence[k] != null) {
                String reversedWord = new StringBuilder(sentence[k]).reverse().toString();
                System.out.println("    " + reversedWord);
            }
        }
        System.out.println();


        System.out.println("=== QUESTION 6 ===");
        Random rand = new Random();
        int randNum = rand.nextInt(256); 
        System.out.println("Generated number: " + randNum);

        int[] binary = new int[8];
        int tempNum = randNum;
        for (int k = 7; k >= 0; k--) {
            binary[k] = tempNum & 1;
            tempNum = tempNum >> 1;
        }

        System.out.print("Binary: ");
        for (int k = 0; k < binary.length; k++) {
            System.out.print(binary[k]);
        }
        System.out.println("\n");
    }

    // Helper method to neatly print matrices for Question 1e & 1f
    public static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            System.out.print("    [ ");
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println("]");
        }
    }
}