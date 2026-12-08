public class VipDiscountTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        check("REGULAR 5 %: 10000 -> 9500",
            calculator.finalAmount(new Order("V1", 10000, "REGULAR")) == 9500);
        check("PREMIUM 10 %: 10000 -> 9000",
            calculator.finalAmount(new Order("V2", 10000, "PREMIUM")) == 9000);
        check("OTHER 0 %: 10000 -> 10000",
            calculator.finalAmount(new Order("V3", 10000, "OTHER")) == 10000);
        check("VIP 20 %: 10000 -> 8000",
            calculator.finalAmount(new Order("V4", 10000, "VIP")) == 8000);

        OrderService service = new OrderService(new MemoryOrderRepository());
        check("VIP order collects 8000 with immediate payment",
            service.processOrder(new Order("V5", 10000, "VIP"), new CreditCardPayment()) == 8000);
        System.out.println("Passed: " + passed);
    }
}
