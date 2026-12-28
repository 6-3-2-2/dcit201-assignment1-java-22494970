/* Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 2 - Inheritance (Test Suite)
 */

public class VehicleTest{
	public static void main(String[] args){
		System.out.println("=== QUESTION 2: VEHICLE INHERITANCE TEST ===\\n");
		Vehicle[] fleet = new Vehicle[4];
		fleet[0] = new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle");
		fleet[1] = new Taxi("GT-5678-24", 10.0, true);
		fleet[2] = new IntercityBus("GX-9012-24", 50, 30.0, "STC");
		fleet[3] = new VipBus("GW-3456-24", 45, 40.0, "VIP Jeoun", true);
		double tripDistance = 20.0;
		for (Vehicle v : fleet){
			System.out.println(v.getDetails());
			System.out.printf(" Fare for %.1f km trip: GHS %.2f\n\n", tripDistance, v.calculateFare(tripDistance));
		}
	}
}