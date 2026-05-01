@FunctionalInterface
interface DiscountCalculator {
    double calculate(double price);
}
public class DiscountDemo {
public static void main(String[] args) {
    DiscountCalculator tenPercent = p -> p * 0.9;
    DiscountCalculator twentyFivePercent = p -> p * 0.75;
    double price = 100;
    System.out.println("Final price after 10% discount: " + tenPercent.calculate(price));
    System.out.println("Final price after 25% discount: " + twentyFivePercent.calculate(price));
}
}   