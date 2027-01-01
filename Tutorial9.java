public class Tutorial9 {

    public static void main(String[] args) {
        // =====================================================================
        // QUESTION 1
        // Write statements for each of the following:
        //   a. Write a static method compare that return true if two objects parameter
        //      (Student s, Teacher t) are belongs to the same class. Otherwise return false.
        //   b. Write a static method isClass that return true if the object parameter (Student s)
        //      is belong to any descendent class of Person. Otherwise return false.
        // =====================================================================
        System.out.println("=== Question 1 ===");
        Person person = new Person("Ali");
        Student student = new Student("Aiman", "24001234");
        Teacher teacher = new Teacher("Dr. Tan", "WIX1002");

        System.out.println("1(a) compare(student, teacher) [same class?]: " + compare(student, teacher));
        Student student2 = new Student("Mei", "24005678");
        System.out.println("1(a) compare(student, student2) [same class?]: " + compare(student, student2));
        System.out.println("1(b) isClass(student) [descendant of Person?]: " + isClass(student));
        System.out.println("1(b) isClass(person) [Person itself, not descendant]: " + isClass(person));
        System.out.println("1(info) " + student + " | " + teacher);

        // =====================================================================
        // QUESTION 2
        // Define a class Organism. The class contains the initial size of the organism and the
        // growth rate. Create a constructor to initialize the instance variables. Then, define a
        // class Animal. Animal is an organism that has extra instance variable which is the
        // amount of eating need. Create a constructor to initialize the instance variable and a
        // method to display the Animal instance variables.
        // =====================================================================
        System.out.println("\n=== Question 2 ===");
        Animal tiger = new Animal(45.5, 0.12, 8.2);
        tiger.display();

        // =====================================================================
        // QUESTION 3
        // Define a class PaySystem. The class consists of the payrate per hour and the number
        // of hours. The class also contains a method to return the total pay for a given amount
        // of hours and a method to display the total payment. Derive a class RegularPay from
        // PaySystem that has a constructor and did not override any base methods. Derived a
        // class SpecialPay from PaySystem that override the base method and return the total
        // pay plus 30% commission.
        // =====================================================================
        System.out.println("\n=== Question 3 ===");
        RegularPay regularPay = new RegularPay(25.0, 40.0);
        System.out.print("RegularPay -> ");
        regularPay.displayTotalPayment();

        SpecialPay specialPay = new SpecialPay(25.0, 40.0);
        System.out.print("SpecialPay (+30% commission) -> ");
        specialPay.displayTotalPayment();

        // =====================================================================
        // QUESTION 4
        // Define a class PurchaseSystem. The class consists of product code, unit price,
        // quantity and total price. Besides the class consists of a method to compute the total
        // price and a display method. Derived a class SugarPurchase from PurchaseSystem.
        // This new class add a sugar weight attributed and override the method to compute the
        // total price as unit price*quantity*sugar weight.
        // =====================================================================
        System.out.println("\n=== Question 4 ===");
        PurchaseSystem normalItem = new PurchaseSystem("P101", 12.50, 3);
        normalItem.computeTotalPrice();
        normalItem.display();

        SugarPurchase sugarItem = new SugarPurchase("S202", 4.20, 2, 1.5);
        sugarItem.computeTotalPrice();
        sugarItem.display();
    }

    // -------------------------------------------------------------------------
    // Q1(a): Static compare method accepting any two Person/Object instances
    // -------------------------------------------------------------------------
    public static boolean compare(Person a, Person b) {
        if (a == null || b == null) {
            return false;
        }
        return a.getClass().equals(b.getClass());
    }

    // -------------------------------------------------------------------------
    // Q1(b): Static isClass method checking if s is a descendant of Person
    // -------------------------------------------------------------------------
    public static boolean isClass(Person s) {
        if (s == null) {
            return false;
        }
        return Person.class.isAssignableFrom(s.getClass()) && s.getClass() != Person.class;
    }

    // -------------------------------------------------------------------------
    // Q1 supporting classes: Person, Student, Teacher
    // -------------------------------------------------------------------------
    static class Person {
        protected String name;

        public Person(String name) {
            this.name = name;
        }
    }

    static class Student extends Person {
        private String matricId;

        public Student(String name, String matricId) {
            super(name);
            this.matricId = matricId;
        }

        @Override
        public String toString() {
            return "Student(" + name + ", " + matricId + ")";
        }
    }

    static class Teacher extends Person {
        private String courseCode;

        public Teacher(String name, String courseCode) {
            super(name);
            this.courseCode = courseCode;
        }

        @Override
        public String toString() {
            return "Teacher(" + name + ", " + courseCode + ")";
        }
    }

    // -------------------------------------------------------------------------
    // Q2: Organism base class and Animal subclass
    // -------------------------------------------------------------------------
    static class Organism {
        protected double initialSize;
        protected double growthRate;

        public Organism(double initialSize, double growthRate) {
            this.initialSize = initialSize;
            this.growthRate = growthRate;
        }
    }

    static class Animal extends Organism {
        private double eatingNeed;

        public Animal(double initialSize, double growthRate, double eatingNeed) {
            super(initialSize, growthRate);
            this.eatingNeed = eatingNeed;
        }

        public void display() {
            System.out.printf("Animal -> Initial Size: %.2f, Growth Rate: %.2f, Eating Need: %.2f%n",
                    initialSize, growthRate, eatingNeed);
        }
    }

    // -------------------------------------------------------------------------
    // Q3: PaySystem, RegularPay (no overridden methods), SpecialPay (+30%)
    // -------------------------------------------------------------------------
    static class PaySystem {
        protected double payRatePerHour;
        protected double hours;

        public PaySystem(double payRatePerHour, double hours) {
            this.payRatePerHour = payRatePerHour;
            this.hours = hours;
        }

        public double computeTotalPay(double hoursWorked) {
            return payRatePerHour * hoursWorked;
        }

        public void displayTotalPayment() {
            System.out.printf("Rate: RM%.2f/hr | Hours: %.2f | Total Pay: RM%.2f%n",
                    payRatePerHour, hours, computeTotalPay(hours));
        }
    }

    static class RegularPay extends PaySystem {
        public RegularPay(double payRatePerHour, double hours) {
            super(payRatePerHour, hours);
        }
    }

    static class SpecialPay extends PaySystem {
        public SpecialPay(double payRatePerHour, double hours) {
            super(payRatePerHour, hours);
        }

        @Override
        public double computeTotalPay(double hoursWorked) {
            return super.computeTotalPay(hoursWorked) * 1.30;
        }
    }

    // -------------------------------------------------------------------------
    // Q4: PurchaseSystem and SugarPurchase subclass
    // -------------------------------------------------------------------------
    static class PurchaseSystem {
        protected String productCode;
        protected double unitPrice;
        protected int quantity;
        protected double totalPrice;

        public PurchaseSystem(String productCode, double unitPrice, int quantity) {
            this.productCode = productCode;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public double computeTotalPrice() {
            totalPrice = unitPrice * quantity;
            return totalPrice;
        }

        public void display() {
            System.out.printf("Code: %s | Unit Price: RM%.2f | Qty: %d | Total Price: RM%.2f%n",
                    productCode, unitPrice, quantity, totalPrice);
        }
    }

    static class SugarPurchase extends PurchaseSystem {
        private double sugarWeight;

        public SugarPurchase(String productCode, double unitPrice, int quantity, double sugarWeight) {
            super(productCode, unitPrice, quantity);
            this.sugarWeight = sugarWeight;
        }

        @Override
        public double computeTotalPrice() {
            totalPrice = unitPrice * quantity * sugarWeight;
            return totalPrice;
        }

        @Override
        public void display() {
            System.out.printf("Code: %s | Unit Price: RM%.2f | Qty: %d | Sugar Weight: %.2f | Total Price: RM%.2f%n",
                    productCode, unitPrice, quantity, sugarWeight, totalPrice);
        }
    }
}