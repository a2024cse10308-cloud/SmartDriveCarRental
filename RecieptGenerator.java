public class ReceiptGenerator {

    public static void generateReceipt(Rental rental,
                                       String paymentMethod) {

        double baseAmount = rental.calculateBaseAmount();
        double addonAmount = rental.calculateAddonAmount();

        double total = baseAmount + addonAmount;

        double discount =
                DiscountManager.calculateDiscount(total);

        double finalAmount =
                DiscountManager.finalAmount(total);

        System.out.println("\n======================================");
        System.out.println("        SMARTDRIVE RENTAL RECEIPT");
        System.out.println("======================================");

        System.out.println("Customer       : "
                + rental.getCustomer().getName());

        System.out.println("Car            : "
                + rental.getCar().getName());

        System.out.println("Rental Days    : "
                + rental.getRentalDays());

        System.out.println("Rent/Day       : ₹"
                + rental.getCar().getRentPerDay());

        System.out.println("--------------------------------------");

        System.out.println("Base Amount    : ₹" + baseAmount);
        System.out.println("Add-ons        : ₹" + addonAmount);
        System.out.println("Total Amount   : ₹" + total);
        System.out.println("Discount       : ₹" + discount);

        System.out.println("--------------------------------------");

        System.out.println("Final Amount   : ₹" + finalAmount);
        System.out.println("Payment Mode   : " + paymentMethod);

        System.out.println("--------------------------------------");
        System.out.println("Booking Status : CONFIRMED");
        System.out.println("======================================");
    }
}