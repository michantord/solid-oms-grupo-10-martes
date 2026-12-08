public class LspPaymentTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    // Mala implementación: viola la postcondición (cobra de más).
    static class Overcharge extends Payment {
        protected long collectNow(long a) { return a + 1; }
    }
    public static void main(String[] args) {
        OrderService service = new OrderService(new MemoryOrderRepository());
        Order card = new Order("L1", 10000, "OTHER");
        Order deferred = new Order("L2", 10000, "OTHER");
        check("CreditCardPayment collects 10000",
            service.processOrder(card, new CreditCardPayment()) == 10000);
        check("DeferredPayment collects 0",
            service.processOrder(deferred, new DeferredPayment()) == 0);
        check("Card order stored", service.findOrder("L1") == card);
        check("Deferred order stored", service.findOrder("L2") == deferred);
        for (Payment p : new Payment[] {new CreditCardPayment(), new DeferredPayment()}) {
            long c = p.pay(10000);
            check(p.getClass().getSimpleName() + " honors 0 <= collected <= amount",
                c >= 0 && c <= 10000);
        }
        boolean rejected = false;
        try { new Overcharge().pay(10000); } catch (IllegalStateException e) { rejected = true; }
        check("Contract violation is detected", rejected);
        System.out.println("Passed: " + passed);
    }
}
