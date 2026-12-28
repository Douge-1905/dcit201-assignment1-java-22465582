// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 2: Inheritance

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is NOT overridden: the Vehicle formula is inherited.

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: Intercity Bus | Company: " + company;
    }
}
