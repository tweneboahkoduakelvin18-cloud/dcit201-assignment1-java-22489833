
// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:2 Inheritance


public class Taxi extends Vehicle{
    private final boolean airConditioned;;
    

    public Taxi(String reg, double baseFare, boolean airConditioned ) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " Air Conditioned: " + airConditioned + ".";
    }


@Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }




}