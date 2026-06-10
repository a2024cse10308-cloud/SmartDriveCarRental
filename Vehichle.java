public class Vehicle {

    protected String name;
    protected String fuelType;
    protected double rentPerDay;

    public Vehicle(String name, String fuelType, double rentPerDay) {
        this.name = name;
        this.fuelType = fuelType;
        this.rentPerDay = rentPerDay;
    }

    public String getName() {
        return name;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public void setRentPerDay(double rentPerDay) {
        this.rentPerDay = rentPerDay;
    }
}