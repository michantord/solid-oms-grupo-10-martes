public class RepositorySubstitutionTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        ListOrderRepository repository = new ListOrderRepository();
        OrderService service = new OrderService(repository);

        Order regular = new Order("R1", 10000, "REGULAR");
        Order premium = new Order("R2", 20000, "PREMIUM");
        check("Alternative repo: immediate payment",
            service.processOrder(regular, new CreditCardPayment()) == 9500);
        check("Alternative repo: deferred payment",
            service.processOrder(premium, new DeferredPayment()) == 0);
        check("Alternative repo: orders saved through OrderService",
            repository.getSaves() == 2);
        check("Alternative repo: stored regular order", service.findOrder("R1") == regular);
        check("Alternative repo: stored deferred order", service.findOrder("R2") == premium);
        check("Alternative repo: unknown order", service.findOrder("missing") == null);
        System.out.println("Passed: " + passed);
    }
}
