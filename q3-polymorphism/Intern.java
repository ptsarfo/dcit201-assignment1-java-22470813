/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 3: Polymorphism - Intern
 */
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
