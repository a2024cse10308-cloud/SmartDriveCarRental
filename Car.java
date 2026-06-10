public class Car extends Vehicle {

    private String category;
    private int seatingCapacity;
    private double rating;
    private boolean available;

    public Car(String name, String category, String fuelType,
               double rentPerDay, int seatingCapacity,
               double rating, boolean available) {

        super(name, fuelType, rentPerDay);

        this.category = category;
        this.seatingCapacity = seatingCapacity;
        this.rating = rating;
        this.available = available;
    }

    public String getCategory() {
        return category;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public double getRating() {
        return rating;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayCarInfo() {

        System.out.println("\n----------------------------------");
        System.out.println("Car Name      : " + name);
        System.out.println("Category      : " + category);
        System.out.println("Fuel Type     : " + fuelType);
        System.out.println("Seats         : " + seatingCapacity);
        System.out.println("Rent/Day      : ₹" + rentPerDay);
        System.out.println("Rating        : " + rating);
        System.out.println("Available     : " + (available ? "Yes" : "No"));
        System.out.println("----------------------------------");
    }
}