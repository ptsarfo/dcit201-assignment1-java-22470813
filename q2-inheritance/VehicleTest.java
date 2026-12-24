/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 2: Inheritance - VehicleTest
 */
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
                new Taxi("GT-5678-23", 10.0, true),
                new IntercityBus("GW-2468-22", 50, 30.0, "STC"),
                new VipBus("GN-1357-24", 40, 60.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}
