// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay(); // each object runs its own calculatePay()
        }
        return total;
    }

    // Overloading (compile-time polymorphism): same name, different parameter lists.
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Pattern matching with instanceof (Java 16+): checks the type and creates
    // a typed variable (h or c) in one step, so no separate cast is needed.
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours", h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f", c.getName(), c.getSalesTotal());
        } else {
            return String.format("%s is on a fixed amount of GHS %.2f", e.getName(), e.calculatePay());
        }
    }
}
