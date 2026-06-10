import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class CarRentalSystem {

    private ArrayList<Car> cars;
    private Scanner sc;

    public CarRentalSystem() {

        cars = new ArrayList<>();
        sc = new Scanner(System.in);

        loadCars();
    }

    // Add Cars to Inventory
    private void loadCars() {

        cars.add(new Car("Swift", "Budget", "Petrol",
                1200, 5, 4.3, true));

        cars.add(new Car("WagonR", "Budget", "Petrol",
                1000, 5, 4.2, true));

        cars.add(new Car("Ertiga", "Family", "Petrol",
                1800, 7, 4.5, true));

        cars.add(new Car("Innova", "Family", "Diesel",
                2500, 7, 4.8, true));

        cars.add(new Car("Creta", "SUV", "Petrol",
                3000, 5, 4.7, true));

        cars.add(new Car("Scorpio", "SUV", "Diesel",
                3500, 7, 4.8, true));

        cars.add(new Car("BMW X1", "Luxury", "Petrol",
                7000, 5, 4.9, true));

        cars.add(new Car("Audi A4", "Luxury", "Petrol",
                8000, 5, 5.0, true));

        cars.add(new Car("Nexon EV", "Electric",
                "Electric", 3200, 5, 4.7, true));

        cars.add(new Car("MG ZS EV", "Electric",
                "Electric", 4200, 5, 4.8, true));
    }

    // Start Application
    public void start() {

        System.out.println("\n=================================");
        System.out.println(" SMARTDRIVE CAR RENTAL SYSTEM ");
        System.out.println("=================================");

        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        if (age < 18) {
            System.out.println("Sorry! You must be 18+ to rent a car.");
            return;
        }

        System.out.print("Enter Mobile Number : ");
        String mobile = sc.nextLine();

        System.out.print("Enter License Number : ");
        String license = sc.nextLine();

        Customer customer =
                new Customer(name, age, mobile, license);

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Get Car Recommendations");
            System.out.println("2. View All Cars");
            System.out.println("3. Search Car");
            System.out.println("4. Sort Cars By Price");
            System.out.println("5. Book Car");
            System.out.println("6. Exit");
            System.out.println("==========================");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    recommendCars();
                    break;

                case 2:
                    displayAllCars();
                    break;

                case 3:
                    searchCar();
                    break;

                case 4:
                    sortCars();
                    break;

                case 5:
                    bookCar(customer);
                    break;

                case 6:
                    System.out.println("Thank You For Visiting!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    // Recommendation Feature
    private void recommendCars() {

        System.out.println("\nChoose Car Type");

        System.out.println("1. Budget");
        System.out.println("2. Family");
        System.out.println("3. SUV");
        System.out.println("4. Luxury");
        System.out.println("5. Electric");

        System.out.print("Enter Choice : ");
        int choice = sc.nextInt();

        String category = "";

        switch (choice) {

            case 1:
                category = "Budget";
                break;

            case 2:
                category = "Family";
                break;

            case 3:
                category = "SUV";
                break;

            case 4:
                category = "Luxury";
                break;

            case 5:
                category = "Electric";
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        System.out.println("\nRecommended Cars:");

        for (Car car : cars) {

            if (car.getCategory().equalsIgnoreCase(category)) {
                car.displayCarInfo();
            }
        }
    }

    // View All Cars
    private void displayAllCars() {

        System.out.println("\nAvailable Cars:");

        for (Car car : cars) {
            car.displayCarInfo();
        }
    }

    // Search Car
    private void searchCar() {

        sc.nextLine();

        System.out.print("Enter Car Name : ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (Car car : cars) {

            if (car.getName()
                    .equalsIgnoreCase(searchName)) {

                car.displayCarInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Car Not Found!");
        }
    }

    // Sorting
    private void sortCars() {

        Collections.sort(cars,
                Comparator.comparingDouble(Car::getRentPerDay));

        System.out.println("\nCars Sorted By Price:");

        for (Car car : cars) {
            car.displayCarInfo();
        }
    }

    // Booking
    private void bookCar(Customer customer) {

        displayAllCars();

        sc.nextLine();

        System.out.print("\nEnter Car Name To Rent : ");
        String selectedCar = sc.nextLine();

        Car chosenCar = null;

        for (Car car : cars) {

            if (car.getName()
                    .equalsIgnoreCase(selectedCar)) {

                chosenCar = car;
                break;
            }
        }

        if (chosenCar == null) {

            System.out.println("Car Not Found!");
            return;
        }

        System.out.print("Enter Rental Days : ");
        int days = sc.nextInt();

        System.out.print("Add GPS? (1-Yes 0-No) : ");
        boolean gps = sc.nextInt() == 1;

        System.out.print("Add Driver? (1-Yes 0-No) : ");
        boolean driver = sc.nextInt() == 1;

        System.out.print("Add Insurance? (1-Yes 0-No) : ");
        boolean insurance = sc.nextInt() == 1;

        Rental rental =
                new Rental(customer,
                        chosenCar,
                        days,
                        gps,
                        driver,
                        insurance);

        double total = rental.calculateTotalAmount();

        double discount =
                DiscountManager.calculateDiscount(total);

        double finalAmount =
                DiscountManager.finalAmount(total);

        System.out.println("\n===============================");
        System.out.println("Rental Summary");
        System.out.println("===============================");

        System.out.println("Customer : "
                + customer.getName());

        System.out.println("Car : "
                + chosenCar.getName());

        System.out.println("Total Amount : ₹"
                + total);

        System.out.println("Discount : ₹"
                + discount);

        System.out.println("Final Amount : ₹"
                + finalAmount);

        System.out.println("===============================");

        System.out.println("\nPayment Method");

        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Cash");

        System.out.print("Select : ");

        int paymentChoice = sc.nextInt();

        String paymentMethod = "";

        switch (paymentChoice) {

            case 1:
                paymentMethod = "UPI";
                break;

            case 2:
                paymentMethod = "CARD";
                break;

            case 3:
                paymentMethod = "CASH";
                break;

            default:
                paymentMethod = "UNKNOWN";
        }

        chosenCar.setAvailable(false);

        ReceiptGenerator.generateReceipt(
                rental,
                paymentMethod);

        System.out.println("\nCar Assigned Successfully!");
    }
}