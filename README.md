# Payroll Management System (Java OOP)

An advanced Java Object-Oriented Programming assignment implementing **Interfaces**, **Abstraction**, **Polymorphism**, **Encapsulation**, **Comparable**, and **Comparator** without downcasting.

## Project Structure
- `payroll/Taxable.java`: Defines `TAX_RATE = 0.15` and `calculateTax()`.
- `payroll/BonusCalculable.java`: Defines `calculateBonus(double score)`.
- `payroll/Employee.java`: Abstract base class with encapsulated fields (`id`, `name`, `joinDate`, `baseSalary`), default tax calculation, and descending `Comparable<Employee>` sort by net salary.
- `payroll/FullTimeEmployee.java`: Adds `allowance`; net salary is `baseSalary + allowance`, bonus is `10% * baseSalary * score`.
- `payroll/ContractorEmployee.java`: Adds `hourlyRate` and `hoursWorked` (`baseSalary = 0.0`); net salary is `hourlyRate * hoursWorked`, bonus is `$500` if `score > 4.0`.
- `payroll/PayrollSystem.java`: Entry point that populates a `List<Employee>`, sorts via `Comparable` and `Comparator`, and computes total taxes and bonuses polymorphically.

## How to Run (JDK 11+)
From the project root directory:
```bash
javac -d out payroll/*.java
java -cp out payroll.PayrollSystem
```
