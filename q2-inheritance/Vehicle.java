/* Name: Michelle Dzidzor Borlor-Boatrie 
 * Student ID: 22494970 
 * Question: Question 2 - Inheritance (Base Class) 
 */ 
public class Vehicle{ 
	private final String registrationNumber; 
	private final int capacity;
	protected double baseFare;
	public static final double RATE_PER_KM = 1.50;
	
	public Vehicle(String registrationNumber, int capacity, double baseFare){ 
		this.registrationNumber = registrationNumber;
		this.capacity = capacity;
		this.baseFare = baseFare;
	} 
	public double calculateFare(double distanceKm){
		return baseFare + (RATE_PER_KM * distanceKm);
	}
	public final String getRegistrationNumber(){
		return registrationNumber;
	}
	public int getCapacity(){
		return capacity;
	}
	public double getBaseFare(){
		return baseFare;
	}
	public String getDetails(){
		return String.format("Reg: %s| Capacity: %d| Base Fare: GHS %.2f", registrationNumber, capacity, baseFare);
	}
}