// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 3: Polymorphism

public class Intern extends Employee {
    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND); // the stipend is stored as Employee's monthlySalary
    }

    // Only getRole() is overridden: calculatePay() from Employee already returns the stipend.
    @Override
    public String getRole() {
        return "Intern";
    }
}
