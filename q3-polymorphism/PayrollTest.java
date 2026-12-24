/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 3: Polymorphism - PayrollTest
 */
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "S001", 4000),
                new HourlyEmployee("Kojo Banku", "S002", 25, 172),
                new CommissionEmployee("Kweku Adjei", "S003", 1400, 20000, 0.05),
                new Intern("Afia Amponsah", "S004")
        };
        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("10% bonus for " + staff[0].getName() + ": GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("15% bonus for " + staff[0].getName() + ": GHS " + Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
