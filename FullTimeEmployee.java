package payroll;

import java.time.LocalDate;

public class FullTimeEmployee extends Employee {
    private double allowance; // البدلات السكنية والصحية

    public FullTimeEmployee(String id, String name, LocalDate joinDate, double baseSalary, double allowance) {
        super(id, name, joinDate, baseSalary);
        this.allowance = allowance;
    }

    public double getAllowance() {
        return allowance;
    }

    @Override
    public double calculateNetSalary() {
        return baseSalary + allowance;
    }

    @Override
    public double calculateBonus(double score) {
        return (baseSalary * 0.10) * score;
    }
}
