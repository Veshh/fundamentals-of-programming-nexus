import java.util.Scanner;

public class Tutorial8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =====================================================================
        // QUESTION 1
        // Write statements for each of the following:
        //   a. Define a class Student.
        //   b. Declare the instance variable that used to store contact number.
        //   c. Create the constructor that initializes the contact number to null.
        //   d. Create another constructor that assign the parameter value to the contact number.
        //   e. Create an accessor and mutator method for the contact number.
        //   f. Create a method that used to display the contact number.
        //   g. Create an object of the class Student.
        //   h. Change the contact number using the mutator method.
        //   i. Create an object of the class Animal.
        //   j. Create an object of the class Animal that used to represent a cat.
        //   k. Create an object of the class Number with the value 20 and 40.
        // =====================================================================
        System.out.println("=== Question 1 ===");
        System.out.println("1(a) Class defined: Student");
        System.out.println("1(b) Instance variable: private String contactNumber;");

        Student s1 = new Student(); // 1(c) & 1(g)
        System.out.println("1(c) No-arg constructor sets contactNumber = null");
        System.out.print("1(g) Created Student s1 -> ");
        s1.displayContactNumber(); // 1(f)

        Student s2 = new Student("011-9876543"); // 1(d)
        System.out.print("1(d) Parameterized constructor Student s2 -> ");
        s2.displayContactNumber();

        System.out.println("1(e) Accessor before setContactNumber(): " + s1.getContactNumber());
        s1.setContactNumber("012-3456789"); // 1(h)
        System.out.print("1(h) Mutator updated s1 -> ");
        s1.displayContactNumber();
        System.out.println("1(e) Accessor after setContactNumber(): " + s1.getContactNumber());

        Animal animal = new Animal(); // 1(i)
        System.out.println("1(i) Created Animal object -> species: " + animal.getSpecies());

        Animal cat = new Animal("cat"); // 1(j)
        System.out.println("1(j) Created Animal object for cat -> species: " + cat.getSpecies());

        Number num = new Number(20, 40); // 1(k)
        System.out.println("1(k) Created Number object -> first: " + num.getFirst() + ", second: " + num.getSecond());

        // =====================================================================
        // QUESTION 2
        // Write statements for each of the following:
        //   a. Define a class Digit.
        //   b. Declare the instance variable that used to store a number.
        //   c. Create a constructor that assign the parameter value to the number.
        //   d. Create a digitMultiplication method that returns the multiplication of the number.
        //      If the number is 1345, the method will return 60.
        //   e. Create a method that used to display the digit multiplication of the number.
        //   f. Create a tester class that displays the digit multiplication of 4567.
        // =====================================================================
        System.out.println("\n=== Question 2 ===");
        System.out.println("2(a) Class defined: Digit");
        System.out.println("2(b) Instance variable: private int number;");
        Digit dSample = new Digit(1345); // 2(c)
        System.out.println("2(c) Constructor assigned number = 1345");
        System.out.println("2(d) digitMultiplication() return value for 1345: " + dSample.digitMultiplication());
        System.out.print("2(e) displayDigitMultiplication() for 1345 -> ");
        dSample.displayDigitMultiplication();
        System.out.print("2(f) DigitTester output for 4567 -> ");
        DigitTester.main(new String[]{});

        // =====================================================================
        // QUESTION 3
        // Create a class that used to represent the 2 dimension coordinate system.
        // The class consists of constructors, instance variables, accessor and mutator
        // method and an output method that display the x-coordinate and y-coordinate.
        // =====================================================================
        System.out.println("\n=== Question 3 ===");
        Coordinate2D point = new Coordinate2D(3.5, -2.0);
        point.display();
        point.setX(7.0);
        point.setY(4.25);
        System.out.println("Updated via accessors: (" + point.getX() + ", " + point.getY() + ")");

        // =====================================================================
        // QUESTION 4 (Interactive)
        // Create a class Payment that accept different type of payment methods such as
        // cash payment, cheque payment and credit card payment. For cash payment, the class
        // accepts the amount in cash; for cheque payment, the class accepts the amount and the
        // cheque number; for credit card payment, the class accepts the amount, card holder
        // name, cardType, expiration date and validation code. Use the same method name for
        // the payment.
        // =====================================================================
        System.out.println("\n=== Question 4 ===");
        runInteractivePayment(sc);

        // =====================================================================
        // QUESTION 5 (Interactive)
        // Create a class Connection. The Connection class keeps track of the number of
        // connections to the server. Whenever an object is created, a connection is established.
        // The class has a disconnect method and a display method that display the number of
        // connections to the server.
        // =====================================================================
        System.out.println("\n=== Question 5 ===");
        runInteractiveConnections(sc);

        sc.close();
    }

    private static void runInteractivePayment(Scanner sc) {
        Payment payment = new Payment();
        boolean done = false;

        while (!done) {
            System.out.println("Choose payment method: 1) Cash  2) Cheque  3) Credit Card  0) Next Question");
            System.out.print("Selection: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    System.out.print("Enter cash amount (RM): ");
                    double cashAmount = readDouble(sc);
                    payment.pay(cashAmount);
                    break;
                case 2:
                    System.out.print("Enter cheque amount (RM): ");
                    double chequeAmount = readDouble(sc);
                    System.out.print("Enter cheque number: ");
                    String chequeNo = sc.nextLine().trim();
                    payment.pay(chequeAmount, chequeNo);
                    break;
                case 3:
                    System.out.print("Enter credit card amount (RM): ");
                    double cardAmount = readDouble(sc);
                    System.out.print("Enter card holder name: ");
                    String holder = sc.nextLine().trim();
                    System.out.print("Enter card type (e.g., Visa, Mastercard): ");
                    String cardType = sc.nextLine().trim();
                    System.out.print("Enter expiration date (MM/YY): ");
                    String exp = sc.nextLine().trim();
                    System.out.print("Enter validation code (CVV): ");
                    String cvv = sc.nextLine().trim();
                    payment.pay(cardAmount, holder, cardType, exp, cvv);
                    break;
                case 0:
                    done = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void runInteractiveConnections(Scanner sc) {
        java.util.List<Connection> pool = new java.util.ArrayList<>();
        boolean done = false;

        while (!done) {
            System.out.println("Action: 1) Connect (new Connection)  2) Disconnect one  3) Display count  0) Exit");
            System.out.print("Selection: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    Connection conn = new Connection();
                    pool.add(conn);
                    System.out.print("Connected #" + pool.size() + " -> ");
                    conn.display();
                    break;
                case 2:
                    if (pool.isEmpty()) {
                        System.out.println("No active Connection objects to disconnect.");
                    } else {
                        Connection target = pool.remove(pool.size() - 1);
                        target.disconnect();
                        System.out.print("Disconnected -> ");
                        target.display();
                    }
                    break;
                case 3:
                    Connection.displayCount();
                    break;
                case 0:
                    done = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            sc.nextLine();
        }
        int val = sc.nextInt();
        sc.nextLine(); // consume trailing newline
        return val;
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.nextLine();
        }
        double val = sc.nextDouble();
        sc.nextLine(); // consume trailing newline
        return val;
    }

    // -------------------------------------------------------------------------
    // Q1(a)-(f), (g)-(h): Student class
    // -------------------------------------------------------------------------
    static class Student {
        private String contactNumber; // 1(b)

        public Student() { // 1(c)
            this.contactNumber = null;
        }

        public Student(String contactNumber) { // 1(d)
            this.contactNumber = contactNumber;
        }

        public String getContactNumber() { // 1(e) accessor
            return contactNumber;
        }

        public void setContactNumber(String contactNumber) { // 1(e) mutator
            this.contactNumber = contactNumber;
        }

        public void displayContactNumber() { // 1(f)
            System.out.println("Contact number: " + contactNumber);
        }
    }

    // -------------------------------------------------------------------------
    // Q1(i)-(j): Supporting Animal class
    // -------------------------------------------------------------------------
    static class Animal {
        private String species;

        public Animal() {
            this.species = "unknown";
        }

        public Animal(String species) {
            this.species = species;
        }

        public String getSpecies() {
            return species;
        }
    }

    // -------------------------------------------------------------------------
    // Q1(k): Supporting Number class
    // -------------------------------------------------------------------------
    static class Number {
        private int first;
        private int second;

        public Number(int first, int second) {
            this.first = first;
            this.second = second;
        }

        public int getFirst() {
            return first;
        }

        public int getSecond() {
            return second;
        }
    }

    // -------------------------------------------------------------------------
    // Q2(a)-(e): Digit class
    // -------------------------------------------------------------------------
    static class Digit {
        private int number; // 2(b)

        public Digit(int number) { // 2(c)
            this.number = number;
        }

        public int digitMultiplication() { // 2(d)
            int temp = Math.abs(number);
            if (temp == 0) {
                return 0;
            }
            int product = 1;
            while (temp > 0) {
                product *= temp % 10;
                temp /= 10;
            }
            return product;
        }

        public void displayDigitMultiplication() { // 2(e)
            System.out.println("Digit multiplication of " + number + " = " + digitMultiplication());
        }
    }

    // -------------------------------------------------------------------------
    // Q2(f): Tester class for Digit (4567 -> 4 * 5 * 6 * 7 = 840)
    // -------------------------------------------------------------------------
    static class DigitTester {
        public static void main(String[] args) {
            Digit d = new Digit(4567);
            d.displayDigitMultiplication();
        }
    }

    // -------------------------------------------------------------------------
    // Q3: 2D Coordinate class
    // -------------------------------------------------------------------------
    static class Coordinate2D {
        private double x;
        private double y;

        public Coordinate2D() {
            this(0.0, 0.0);
        }

        public Coordinate2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public void setX(double x) {
            this.x = x;
        }

        public double getY() {
            return y;
        }

        public void setY(double y) {
            this.y = y;
        }

        public void display() {
            System.out.printf("Coordinate: (%.2f, %.2f)%n", x, y);
        }
    }

    // -------------------------------------------------------------------------
    // Q4: Payment class with overloaded pay(...) methods
    // -------------------------------------------------------------------------
    static class Payment {
        public void pay(double amount) {
            System.out.printf("Cash payment: RM%.2f%n", amount);
        }

        public void pay(double amount, String chequeNumber) {
            System.out.printf("Cheque payment: RM%.2f | Cheque No: %s%n", amount, chequeNumber);
        }

        public void pay(double amount, String cardHolderName, String cardType,
                        String expirationDate, String validationCode) {
            System.out.printf("Credit card payment: RM%.2f | Holder: %s | Type: %s | Exp: %s | CVV: %s%n",
                    amount, cardHolderName, cardType, expirationDate, validationCode);
        }
    }

    // -------------------------------------------------------------------------
    // Q5: Connection class tracking active server connections
    // -------------------------------------------------------------------------
    static class Connection {
        private static int activeConnections = 0;
        private boolean connected;

        public Connection() {
            activeConnections++;
            this.connected = true;
        }

        public void disconnect() {
            if (connected) {
                activeConnections--;
                connected = false;
            }
        }

        public void display() {
            displayCount();
        }

        public static void displayCount() {
            System.out.println("Active connections to server: " + activeConnections);
        }
    }
}