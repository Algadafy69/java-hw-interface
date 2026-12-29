package payroll;

public interface Taxable {
    double TAX_RATE = 0.15; // المعدل الافتراضي للضريبة 15%
    double calculateTax();
}
