package payroll;

import java.time.LocalDate;

public class ContractorEmployee extends Employee {
    private double hourlyRate;  // أجر الساعة
    private double hoursWorked; // ساعات العمل

    public ContractorEmployee(String id, String name, LocalDate joinDate, double hourlyRate, double hoursWorked) {
        super(id, name, joinDate, 0.0); // تثبيت الراتب الأساسي بـ 0
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculateNetSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculateBonus(double score) {
        return (score > 4.0) ? 500.0 : 0.0;
    }
}
