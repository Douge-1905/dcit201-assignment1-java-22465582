// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-5678-23", 15, 3.00, "Madina - Circle"),
            new Taxi("AS-1111-22", 10.00, false),
            new Taxi("AS-2222-24", 10.00, true),
            new IntercityBus("GE-3333-21", 50, 20.00, "STC"),
            new VipBus("GN-4444-24", 45, 30.00, "Golden Express", true)
        };

        double km = 20;
        for (Vehicle v : vehicles) {
            // Each object runs its own version of getDetails() and calculateFare()
            System.out.println(v.getDetails());
            System.out.println("  Fare for " + (int) km + " km: GHS " + String.format("%.2f", v.calculateFare(km)));
        }
    }
}
