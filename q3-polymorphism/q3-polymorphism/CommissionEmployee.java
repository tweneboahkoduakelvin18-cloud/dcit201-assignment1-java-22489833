
// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:3 Polymorphism


public class CommissionEmployee extends Employee {
    private double commissionRate;
    private double SalesTotal;


    public CommissionEmployee(String name, String staffId,double baseSalary, double commissionRate, double salesTotal) {
        super(name, staffId, baseSalary);
        this.commissionRate = commissionRate;
        this.SalesTotal = salesTotal;
    }

public double getSalesTotal() {
        return SalesTotal;
    }

    
    @Override
    public double calculatePay() {
        return super.calculatePay() + (commissionRate * SalesTotal);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
    
}
