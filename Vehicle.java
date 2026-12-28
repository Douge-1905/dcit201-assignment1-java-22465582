// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 2: Inheritance

public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare; // protected: subclasses can use it in their fare formulas

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // final: no subclass can override how the registration number is returned
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
