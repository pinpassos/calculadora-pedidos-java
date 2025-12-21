public class OrderCalculator {
    public double applyDiscount(double totalPrice) {
        double discount = 0;

        if (totalPrice >= 1000) {
            discount = totalPrice * 0.10;
        } else if (totalPrice >= 500) {
            discount = totalPrice * 0.05;
        }

        return totalPrice - discount;
    }
}