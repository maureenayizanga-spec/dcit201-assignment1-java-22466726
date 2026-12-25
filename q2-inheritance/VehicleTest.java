// Name: Ayizanga Maureen Anuwe
// Student ID: 22466726
// Question: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.0, "Madina - Legon"),
                new Taxi("GT-5678-23", 10.0, true),
                new IntercityBus("AS-9012-22", 45, 50.0, "STC"),
                new VipBus("GW-3456-25", 30, 60.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
