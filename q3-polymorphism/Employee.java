/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 3 - Polymorphism (Base Class)
 */

public class Employee{
	private String name;
	private String employeeId;
	protected double basicSalary;

	public Employee(String name, String employeeId, double basicSalary){
		this.name = name;
		this.employeeId = employeeId;
		this.basicSalary = basicSalary;
	}
	public double calculatePay(){
		return basicSalary;
	}
	public double calculatePay(double bonus){
		return basicSalary + bonus;
	}
	public double calculatePay(double bonus, double taxRate){
		return (basicSalary + bonus) * (1.0 - taxRate);
	}
	public String getRole(){
		return "Generic Employee";
	}
	public String getName(){
		return name;
	}
	public String getEmployeeId(){
		return employeeId;
	}
	public double getBasicSalary(){
		return basicSalary;
	}
	public String getDetails(){
		return String.format("ID: %s| Name: %s| Role: %s| Basic Salary: GHS %.2f", employeeId, name, getRole(), basicSalary);
	}
}