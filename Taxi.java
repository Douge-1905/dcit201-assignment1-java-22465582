// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;

    // A taxi always seats 4, so capacity is not a parameter.
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km); // normal Vehicle fare
        if (airConditioned) {
            fare = fare * 1.20; // 20% extra for A/C
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: Taxi | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
