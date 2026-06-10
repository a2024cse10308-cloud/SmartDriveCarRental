public class Rental {

    private Customer customer;
    private Car car;
    private int rentalDays;

    private boolean gps;
    private boolean driver;
    private boolean insurance;

    public Rental(Customer customer,
                  Car car,
                  int rentalDays,
                  boolean gps,
                  boolean driver,
                  boolean insurance) {

        this.customer = customer;
        this.car = car;
        this.rentalDays = rentalDays;
        this.gps = gps;
        this.driver = driver;
        this.insurance = insurance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Car getCar() {
        return car;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public boolean hasGps() {
        return gps;
    }

    public boolean hasDriver() {
        return driver;
    }

    public boolean hasInsurance() {
        return insurance;
    }

    public double calculateBaseAmount() {
        return car.getRentPerDay() * rentalDays;
    }

    public double calculateAddonAmount() {

        double amount = 0;

        if (gps) {
            amount += 200 * rentalDays;
        }

        if (driver) {
            amount += 1000 * rentalDays;
        }

        if (insurance) {
            amount += 500 * rentalDays;
        }

        return amount;
    }

    public double calculateTotalAmount() {
        return calculateBaseAmount() + calculateAddonAmount();
    }
}