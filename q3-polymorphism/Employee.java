/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 3: Polymorphism - Employee
 */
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

    @Override
    public String toString() {
        return "Staff ID: " + getStaffId() + " | Name: " + getName() + " | Role: " + getRole() + " | Pay: "
                + calculatePay();
    }
}
