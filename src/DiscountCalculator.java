import java.util.Map;

public class DiscountCalculator {
    private static final DiscountPolicy NO_DISCOUNT = totalCents -> totalCents;
    private final Map<String, DiscountPolicy> policies;

    public DiscountCalculator() { this(DiscountPolicies.defaults()); }

    public DiscountCalculator(Map<String, DiscountPolicy> policies) {
        this.policies = policies;
    }

    // Customer types without a registered policy get no discount.
    public long finalAmount(Order order) {
        return policies.getOrDefault(order.getCustomerType(), NO_DISCOUNT)
            .apply(order.getTotalCents());
    }
}
