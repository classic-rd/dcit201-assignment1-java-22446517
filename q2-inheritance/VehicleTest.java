// Name: DJANGMATEY RAPHAEL KOFI | Student ID: 22446517
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.00, true),
            new IntercityBus("AS-2222-22", 45, 20.00, "STC"),
            new VipBus("GT-9999-25", 40, 20.00, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}