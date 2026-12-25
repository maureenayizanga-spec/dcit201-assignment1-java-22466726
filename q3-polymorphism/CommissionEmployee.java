// Name: Ayizanga Maureen Anuwe
// Student ID: 22466726
// Question: 3
public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String id, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, id, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() { return "Commission"; }
}
