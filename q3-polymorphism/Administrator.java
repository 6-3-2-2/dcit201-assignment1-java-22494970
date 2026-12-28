/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 3 - Polymorphism (Administrator Subclass)
 */

public class Administrator extends Employee{
    private String officeLocation;
    private double allowance;

    public Administrator(String name, String employeeId, double basicSalary, String officeLocation, double allowance){
        super(name, employeeId, basicSalary);
        this.officeLocation = officeLocation;
        this.allowance = allowance;
    }
    public String getOfficeLocation(){
        return officeLocation;
    }
    public double getAllowance(){
        return allowance;
    }
    @Override
    public double calculatePay(){
        return basicSalary + allowance;
    }
    @Override
    public String getRole(){
        return "Administrator";
    }
    @Override
    public String getDetails(){
        return super.getDetails() + String.format("| Office: %s| Allowance: GHS %.2f", officeLocation, allowance);
    }
}