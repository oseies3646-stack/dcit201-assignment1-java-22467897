/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 2: Inheritance (Transport Fares) - test program
 */
public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GW-5521-23", 18, 3.00, "Circle - Madina"),
            new Taxi("GT-9087-22", 10.00, false),
            new Taxi("GE-4410-25", 10.00, true),
            new IntercityBus("AS-2210-24", 60, 20.00, "OA Travel"),
            new VipBus("GN-7700-25", 45, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        System.out.println("Trip distance: " + km + " km\n");

        for (Vehicle v : fleet) {
            System.out.println(v.getClass().getSimpleName());
            System.out.println("  " + v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}
