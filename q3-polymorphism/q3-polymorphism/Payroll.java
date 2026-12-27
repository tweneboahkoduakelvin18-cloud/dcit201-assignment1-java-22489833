// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:3 Polymorphism

public class Payroll {
public static double totalPayroll(Employee[]staff) {
    double total = 0;
    for (Employee e : staff) {
        total += e.calculatePay();
    }
    return total;
}


public static double calculateBonus(Employee e){
return calculateBonus(e , 0.10);

}

public static double calculateBonus(Employee e, double percent){
    return e.calculatePay() * percent;
}

public static String describe(Employee e){
    if (e instanceof HourlyEmployee hourly){
      return e.getname()+" worked " + hourly.gethoursWorked()+ " hours";
    } 
    else if (e instanceof CommissionEmployee commission){
    return e.getname()+" sold GHS"+commission.getSalesTotal();
}else if (e instanceof Intern ){
    return e.getname()+" is on a fixed stipend of GHS " +e.calculatePay();
}
else{
    return e.getname()+" is on a fixed salary of GHS " +e.calculatePay();
}
}
}   
