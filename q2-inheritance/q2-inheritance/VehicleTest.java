
// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:2 Inheritance

public class VehicleTest {
public static void main(String[] args){

    Vehicle[] vehicles={
        new Vehicle("GR-6747-27", 4, 10.0),
        new Trotro("GR-7577-25", 20, 12.0, "Madina - Adenta"),
        new Taxi("GR-8776-26", 15.0, true),
        new IntercityBus("GR-3218-26 ", 40, 20.0, "STC"),
        new VipBus("GR-5355-26", 60, 50.00, "KTK Transports", true)
    
    };
    for (Vehicle vehicle : vehicles) {
        System.out.println(vehicle.getDetails());
        System.out.println("Fare for 20 km:GHS " + vehicle.calculateFare(20));
    
 System.out.println("------------------------------------------------------------------------------");
}

}

}