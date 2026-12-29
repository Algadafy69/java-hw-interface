package payroll;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PayrollSystem {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee("E101", "Ahmed Ali", LocalDate.of(2022, 3, 15), 4000, 800));
        employees.add(new FullTimeEmployee("E102", "Sara Omar", LocalDate.of(2020, 7, 1), 5000, 1000));
        employees.add(new ContractorEmployee("C201", "Khaled Noor", LocalDate.of(2023, 11, 20), 45, 120));
        employees.add(new ContractorEmployee("C202", "Mona Hassan", LocalDate.of(2021, 5, 10), 50, 90));

        // 1. الفرز الطبيعي التنازلي حسب صافي الراتب (Comparable)
        Collections.sort(employees);
        System.out.println("=== Sorted by Net Salary (Descending - Comparable) ===");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // 2. الفرز حسب تاريخ الانضمام (Comparator)
        Comparator<Employee> byJoinDate = Comparator.comparing(Employee::getJoinDate);
        employees.sort(byJoinDate);
        System.out.println("\n=== Sorted by Join Date (Seniority - Comparator) ===");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // 3. حساب إجمالي الضرائب والمكافآت عبر Polymorphism بدون Downcasting
        double[] scores = {4.5, 3.8, 4.2, 3.5};
        double totalTaxes = 0.0;
        double totalBonuses = 0.0;

        System.out.println("\n=== Taxes & Bonuses Breakdown ===");
        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);
            double tax = emp.calculateTax();
            double bonus = emp.calculateBonus(scores[i]);

            totalTaxes += tax;
            totalBonuses += bonus;

            System.out.printf("%s | Score: %.1f | Tax: $%.2f | Bonus: $%.2f%n",
                    emp.getName(), scores[i], tax, bonus);
        }

        System.out.println("\n=== Financial Summary ===");
        System.out.printf("Total Taxes:   $%.2f%n", totalTaxes);
        System.out.printf("Total Bonuses: $%.2f%n", totalBonuses);
    }
}
