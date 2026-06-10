public class DiscountManager {

    public static double calculateDiscount(double totalAmount) {

        double discount = 0;

        if (totalAmount > 20000) {
            discount = totalAmount * 0.10;
        }

        return discount;
    }

    public static double finalAmount(double totalAmount) {
        return totalAmount - calculateDiscount(totalAmount);
    }
}