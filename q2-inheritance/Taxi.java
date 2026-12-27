/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 2: Inheritance (Transport Fares)
 */
public class Taxi extends Vehicle {

    private static final int TAXI_CAPACITY = 4;
    private static final double AIR_CON_SURCHARGE = 1.20; // +20%

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normalFare = super.calculateFare(km);
        return airConditioned ? normalFare * AIR_CON_SURCHARGE : normalFare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
