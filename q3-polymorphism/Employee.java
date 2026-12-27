/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 3: Polymorphism (Staff Payroll)
 */
import java.util.Locale;

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    // Uses getRole() and calculatePay() (not the fields) so each subclass shows its own values.
    @Override
    public String toString() {
        return String.format(Locale.US, "[%s] %s | Role: %s | Pay: GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}
