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

## Example Output

### 1. Sorted by Net Salary (Descending - Comparable)
- `Sara Omar` (`E102`): Net Salary = `$6000.00` (`5000 + 1000`)
- `Khaled Noor` (`C201`): Net Salary = `$5400.00` (`45 * 120`)
- `Ahmed Ali` (`E101`): Net Salary = `$4800.00` (`4000 + 800`)
- `Mona Hassan` (`C202`): Net Salary = `$4500.00` (`50 * 90`)

### 2. Sorted by Join Date (Seniority - Comparator)
- `Sara Omar` (`2020-07-01`)
- `Mona Hassan` (`2021-05-10`)
- `Ahmed Ali` (`2022-03-15`)
- `Khaled Noor` (`2023-11-20`)

### 3. Taxes & Bonuses Calculation (Polymorphism, Scores: 4.5, 3.8, 4.2, 3.5)
- `Ahmed Ali`: Tax = `$720.00` (15% of `$4800`), Bonus = `$1800.00` (`10% * 4000 * 4.5`)
- `Sara Omar`: Tax = `$900.00` (15% of `$6000`), Bonus = `$1900.00` (`10% * 5000 * 3.8`)
- `Khaled Noor`: Tax = `$810.00` (15% of `$5400`), Bonus = `$500.00` (`score > 4.0`)
- `Mona Hassan`: Tax = `$675.00` (15% of `$4500`), Bonus = `$0.00` (`score <= 4.0`)

- **Total Taxes:** `$3105.00`
- **Total Bonuses:** `$4200.00`
