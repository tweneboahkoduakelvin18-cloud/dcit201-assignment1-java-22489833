// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:3 Polymorphism


public class Employee {
private String name;
private String staffId;
private double monthlySalary;

public Employee(String name, String staffId, double monthlySalary) {
this.name = name;
this.staffId = staffId;
this.monthlySalary = monthlySalary;
}

public String getname() {
return name;
}   
public String getstaffId() {
return staffId;         
}     


public void setname(String name) {
this.name = name;
}
public void setstaffId(String staffId) {
this.staffId = staffId;
}
 

public double calculatePay(){
return monthlySalary;   
}
public String getRole(){
    return "Salaried";
}


@Override
public String toString() {
return "Staff ID: " + staffId + "| Name: " + name + "| Role: " + getRole() + "| Pay: GHS " + String.format("%.2f", calculatePay());

}

}