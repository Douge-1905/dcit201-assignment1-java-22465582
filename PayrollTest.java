// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kwame Asare", "S001", 4500),
            new HourlyEmployee("Efua Owusu", "H002", 25.0, 180),          // 20 hours overtime
            new CommissionEmployee("Yaw Darko", "C003", 2000, 30000, 0.05),
            new Intern("Akosua Frimpong", "I004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e); // calls toString(), which calls each object's own getRole() and calculatePay()
        }
        System.out.println();

        System.out.println("--- Overtime check ---");
        HourlyEmployee partTime = new HourlyEmployee("Kojo Mensah", "H005", 25.0, 100);
        System.out.println("100 hours (no overtime): " + partTime);
        System.out.println("180 hours (20 overtime): " + staff[1]);
        System.out.println();

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.println();

        System.out.println("--- Bonuses for " + staff[1].getName() + " ---");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf("Custom bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[1], 15));
        System.out.println();

        System.out.println("--- describe() ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
