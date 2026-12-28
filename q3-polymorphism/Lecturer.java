/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 3 - Polymorphism (Lecturer Subclass)
 */

public class Lecturer extends Employee{
    private String department;
    private int numberOfPublications;

    public Lecturer(String name, String employeeId, double basicSalary, String department, int numberOfPublications){
        super(name, employeeId, basicSalary);
        this.department = department;
        this.numberOfPublications = numberOfPublications;
    }
    public String getDepartment(){
        return department;
    }
    public int getNumberOfPublications(){
        return numberOfPublications;
    }
    @Override
    public double calculatePay(){
        return basicSalary + (numberOfPublications * 500.0);
    }
    @Override
    public String getRole(){
        return "Lecturer";
    }
    @Override
    public String getDetails(){
        return super.getDetails() + String.format("| Dept: %s| Publications: %d", department, numberOfPublications);
    }
}