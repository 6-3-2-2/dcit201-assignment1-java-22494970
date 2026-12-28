/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 3 - Polymorphism (Test Suite)
 */

public class PayrollTest{
    public static void main(String[] args) {
        System.out.println("=== QUESTION 3: STAFF PAYROLL POLYMORPHISM TEST ===\n");

        System.out.println("--- 1. Polymorphic Staff Array &amp; Run-Time Dispatch ---");
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Generic Staff", "EMP-000", 3000.0);
        staff[1] = new Lecturer("Dr. Kwame Appiah", "LEC-101", 6000.0, "Computer Science", 5);
        staff[2] = new Administrator("Abena Osei", "ADM-202", 4500.0, "Registry", 800.0);

        for (Employee emp : staff) {
            System.out.println(emp.getDetails());
            System.out.printf("   Calculated Pay (%s): GHS %.2f\n\n", emp.getRole(), emp.calculatePay());
        }

        System.out.println("--- 2. Compile-Time Polymorphism (Method Overloading) ---");
        Employee emp = staff[0];

        System.out.printf("Base Pay calculatePay(): GHS %.2f\n", emp.calculatePay());
        System.out.printf("With Bonus calculatePay(500.0): GHS %.2f\n", emp.calculatePay(500.0));
        System.out.println("With Bonus & 15% Tax calculatePay(500.0, 0.15): GHS " + String.format("%.2f", emp.calculatePay(500.0, 0.15)));
    }
}