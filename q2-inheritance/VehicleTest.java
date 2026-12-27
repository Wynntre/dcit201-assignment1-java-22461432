// Name: Edem Wynn Ankora | Student ID: 22461432 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-2222-22", 50, 40.00, "STC"),
            new VipBus("GW-9999-25", 40, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}