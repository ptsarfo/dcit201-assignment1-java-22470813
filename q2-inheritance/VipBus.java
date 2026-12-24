/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 2: Inheritance - VipBus
 */
public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        fare = fare * 1.5;
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + hasWifi;
    }
}
