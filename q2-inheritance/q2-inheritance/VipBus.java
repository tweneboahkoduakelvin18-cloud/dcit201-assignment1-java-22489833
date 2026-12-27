
// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:2 Inheritance


public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wifi: " + hasWifi + ".";
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
            fare = fare * 1.5;
            return fare;
        
    }



}