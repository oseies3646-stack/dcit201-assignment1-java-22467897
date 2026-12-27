/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 3: Polymorphism (Staff Payroll) - test program
 */
public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Dr. Afia Boateng", "S001", 6000.00),
            new HourlyEmployee("Kofi Mensah", "H002", 25.00, 180),     // 160 normal + 20 overtime
            new CommissionEmployee("Adjoa Owusu", "C003", 2000.00, 50000.00, 0.05),
            new Intern("Kwesi Osei", "I004")
        };

        System.out.println("=== Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%n=== Total payroll: GHS %.2f ===%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[1];
        System.out.println("\n=== Bonus for " + chosen.getName() + " ===");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(chosen));
        System.out.printf("Bonus at 15%%:        GHS %.2f%n", Payroll.calculateBonus(chosen, 15));

        System.out.println("\n=== describe() ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // Boundary check: exactly 160 hours has no overtime.
        System.out.println("\n=== Extra check: exactly 160 hours ===");
        System.out.println(new HourlyEmployee("Boundary Case", "H099", 25.00, 160));
    }
}
