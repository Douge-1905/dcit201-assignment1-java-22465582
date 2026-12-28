// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 2: Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5; // 1.5 times the IntercityBus fare
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | VIP | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
