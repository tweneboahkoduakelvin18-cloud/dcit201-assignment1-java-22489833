// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:3 Polymorphism


public class PayrollTest {

public static void main(String[] args) {

Employee e1 = new Employee("Kwame Excell", "22478738", 5000);

HourlyEmployee e2 = new HourlyEmployee("Ama Fosuwaa", "22478739", 80, 180);

CommissionEmployee e3 = new CommissionEmployee("Kofi Adu", "22478740", 2000, 10000, 10.5);
 
Intern e4 = new Intern("Akosua Mansah", "22478741");
    
Employee[] staff = {e1, e2, e3, e4};    
System.out.println("STAFF PAYROLL DETAILS");

for (Employee e : staff) {
System.out.println(e);
System.out.println("---------------------------------------------------------------------");
}
        
        
System.out.println("Total Payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));


System.out.println("\nBONUS CALCULATIONS");

System.out.println("10% Bonus: GHS " + Payroll.calculateBonus(e1));

System.out.println("20% Bonus: GHS "+ Payroll.calculateBonus(e1, 0.20));

    
System.out.println("\nEMPLOYEE DESCRIPTIONS");

for (Employee e : staff) {
System.out.println(Payroll.describe(e));
}



}





}