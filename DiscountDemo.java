@FunctionalInterface
interface DiscountCalculator {

    // ===== TODO 1 =====
    double calculate(double price);
}

public class DiscountDemo {
    public static void main(String[] args) {

        // ===== TODO 2 =====
        DiscountCalculator discount1 = (price) -> price * 0.9;

        // ===== TODO 3 =====
        DiscountCalculator discount2 = (price) -> price * 0.75;

        double price = 100;

        // ===== TODO 4 =====
        System.out.println("Final price after 10% discount: " + discount1.calculate(price));

        // ===== TODO 5 =====
        System.out.println("Final price after 25% discount: " + discount2.calculate(price));
    }
}
