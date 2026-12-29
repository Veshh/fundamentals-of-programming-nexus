import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class Tutorial7 {

    public static void main(String[] args) {
        // =====================================================================
        // QUESTION 1
        // Write statements for each of the following:
        //   a. Store ten random integers within 0 to 1000 to a text file name integer.txt.
        //   b. Read from the text file generated in a. Display all the integer and the largest integer.
        //   c. Store ten random integers within 0 to 1000 to a binary file name integer.dat.
        //   d. Read from the binary file generated in c. Display all the integer and the average.
        // =====================================================================
        System.out.println("=== Question 1 ===");
        q1a_writeTextFile();
        q1b_readTextFileAndMax();
        q1c_writeBinaryFile();
        q1d_readBinaryFileAndAverage();

        // =====================================================================
        // QUESTION 2
        // Correct the error for the following statements.
        //   a. PrintWriter out = new PrintWriter(new FileOutputStream("d:\data\matrix.txt"));
        //   b. try { PrintWriter out = new PrintWriter(new FileOutputStream("data.txt")); out.close(); }
        //      catch (FileNotFoundException e) { System.out.println("Problem with file output"); }
        //   c. int num; Scanner a = new Scanner(new FileInputStream("data.dat")); num = a.readInt(); a.close();
        //   d. ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("data.dat")); o.print('A'); o.close();
        // =====================================================================
        System.out.println("\n=== Question 2 ===");
        q2a_fixedPrintWriterPath();
        q2b_fixedTryWithResources();
        q2c_fixedScannerRead();
        q2d_fixedObjectOutputStream();

        // =====================================================================
        // QUESTION 3
        // Write a program that convert a sentence into binary number (ASCII code 8 bit)
        // and store it in a text file named data.txt. Then, read from the text file
        // and display the sentence.
        // =====================================================================
        System.out.println("\n=== Question 3 ===");
        q3_sentenceToBinaryFileAndDecode();
    }

    // -------------------------------------------------------------------------
    // Q1(a): Store 10 random integers (0..1000) in integer.txt
    // -------------------------------------------------------------------------
    private static void q1a_writeTextFile() {
        Random rand = new Random();
        try (PrintWriter out = new PrintWriter(new FileOutputStream("integer.txt"))) {
            for (int i = 0; i < 10; i++) {
                out.println(rand.nextInt(1001)); // 0 to 1000 inclusive
            }
            System.out.println("1(a) Wrote 10 random integers to integer.txt");
        } catch (IOException e) {
            System.out.println("1(a) Error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Q1(b): Read integer.txt, display all integers and the largest integer
    // -------------------------------------------------------------------------
    private static void q1b_readTextFileAndMax() {
        try (Scanner in = new Scanner(new File("integer.txt"))) {
            int max = Integer.MIN_VALUE;
            System.out.print("1(b) Integers in integer.txt: ");
            while (in.hasNextInt()) {
                int val = in.nextInt();
                System.out.print(val + " ");
                if (val > max) {
                    max = val;
                }
            }
            System.out.println("\n1(b) Largest integer: " + max);
        } catch (FileNotFoundException e) {
            System.out.println("1(b) Error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Q1(c): Store 10 random integers (0..1000) in binary file integer.dat
    // -------------------------------------------------------------------------
    private static void q1c_writeBinaryFile() {
        Random rand = new Random();
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("integer.dat"))) {
            for (int i = 0; i < 10; i++) {
                out.writeInt(rand.nextInt(1001));
            }
            System.out.println("1(c) Wrote 10 random integers to integer.dat");
        } catch (IOException e) {
            System.out.println("1(c) Error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Q1(d): Read integer.dat, display all integers and the average
    // -------------------------------------------------------------------------
    private static void q1d_readBinaryFileAndAverage() {
        int sum = 0;
        int count = 0;
        System.out.print("1(d) Integers in integer.dat: ");
        try (DataInputStream in = new DataInputStream(new FileInputStream("integer.dat"))) {
            while (true) {
                int val = in.readInt();
                System.out.print(val + " ");
                sum += val;
                count++;
            }
        } catch (EOFException e) {
            // Expected end of binary stream
        } catch (IOException e) {
            System.out.println("\n1(d) Error: " + e.getMessage());
            return;
        }
        double avg = (count == 0) ? 0.0 : (double) sum / count;
        System.out.printf("%n1(d) Average: %.2f%n", avg);
    }

    // -------------------------------------------------------------------------
    // Q2(a) Fix: Escape backslashes (\\) in Windows path + handle IOException
    //   Original error: invalid escape sequences \d and \m; unhandled exception.
    // -------------------------------------------------------------------------
    private static void q2a_fixedPrintWriterPath() {
        try (PrintWriter out = new PrintWriter(new FileOutputStream("d:\\data\\matrix.txt"))) {
            out.println("Sample");
            System.out.println("2(a) Fixed statement compiled (path: d:\\\\data\\\\matrix.txt)");
        } catch (IOException e) {
            System.out.println("2(a) Expected if D:\\data doesn't exist: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Q2(b) Fix: Use try-with-resources so stream is always closed on error,
    //   and catch IOException (covers FileNotFoundException too).
    // -------------------------------------------------------------------------
    private static void q2b_fixedTryWithResources() {
        try (PrintWriter out = new PrintWriter(new FileOutputStream("data.txt"))) {
            System.out.println("2(b) Opened and safely closed data.txt");
        } catch (IOException e) {
            System.out.println("Problem with file output");
        }
    }

    // -------------------------------------------------------------------------
    // Q2(c) Fix: Scanner has nextInt(), not readInt(); also handle checked
    //   FileNotFoundException. (Note: for binary data.dat, DataInputStream is better.)
    // -------------------------------------------------------------------------
    private static void q2c_fixedScannerRead() {
        try (FileInputStream fis = new FileInputStream("data.dat");
             Scanner a = new Scanner(fis)) {
            if (a.hasNextInt()) {
                int num = a.nextInt();
                System.out.println("2(c) Read int: " + num);
            } else {
                System.out.println("2(c) No int token found in data.dat");
            }
        } catch (FileNotFoundException e) {
            System.out.println("2(c) File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("2(c) I/O error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Q2(d) Fix: ObjectOutputStream has no print() method; use writeChar() /
    //   writeObject(), and handle IOException.
    // -------------------------------------------------------------------------
    private static void q2d_fixedObjectOutputStream() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("data.dat"))) {
            o.writeChar('A');
            System.out.println("2(d) Wrote 'A' using writeChar()");
        } catch (IOException e) {
            System.out.println("2(d) Error: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Q3: Convert sentence to 8-bit ASCII binary -> data.txt -> show encoded
    //     binary -> read & decode sentence
    // -------------------------------------------------------------------------
    private static void q3_sentenceToBinaryFileAndDecode() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Encode to 8-bit binary strings separated by spaces
        try (PrintWriter out = new PrintWriter(new FileOutputStream("data.txt"))) {
            for (int i = 0; i < sentence.length(); i++) {
                int ascii = sentence.charAt(i);
                String binary8 = String.format("%8s", Integer.toBinaryString(ascii)).replace(' ', '0');
                out.print(binary8 + (i < sentence.length() - 1 ? " " : ""));
            }
        } catch (IOException e) {
            System.out.println("3) Error writing data.txt: " + e.getMessage());
            return;
        }

        // Read back encoded binary from data.txt, display it, and decode
        StringBuilder encodedFromFile = new StringBuilder();
        StringBuilder decoded = new StringBuilder();
        try (Scanner in = new Scanner(new File("data.txt"))) {
            while (in.hasNext()) {
                String byteStr = in.next();
                if (encodedFromFile.length() > 0) {
                    encodedFromFile.append(' ');
                }
                encodedFromFile.append(byteStr);

                int charCode = Integer.parseInt(byteStr, 2);
                decoded.append((char) charCode);
            }
        } catch (FileNotFoundException e) {
            System.out.println("3) Error reading data.txt: " + e.getMessage());
            return;
        }

        System.out.println("3) Encoded 8-bit binary (from data.txt): " + encodedFromFile);
        System.out.println("Decoded sentence from data.txt: " + decoded);
    }
}