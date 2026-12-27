/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 2: Inheritance (Transport Fares)
 */
public class VipBus extends IntercityBus {

    private static final double VIP_MULTIPLIER = 1.5;

    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return VIP_MULTIPLIER * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
