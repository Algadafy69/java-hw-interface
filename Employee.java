package payroll;

import java.time.LocalDate;

public abstract class Employee implements Taxable, BonusCalculable, Comparable<Employee> {
    private String id;
    private String name;
    private LocalDate joinDate;
    protected double baseSalary;

    public Employee(String id, String name, LocalDate joinDate, double baseSalary) {
        this.id = id;
        this.name = name;
        this.joinDate = joinDate;
        this.baseSalary = baseSalary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public abstract double calculateNetSalary();

    @Override
    public double calculateTax() {
        return calculateNetSalary() * TAX_RATE;
    }

    @Override
    public int compareTo(Employee other) {
        return Double.compare(other.calculateNetSalary(), this.calculateNetSalary());
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-12s | Join Date: %s | Net Salary: $%.2f",
                id, name, joinDate, calculateNetSalary());
    }
}
