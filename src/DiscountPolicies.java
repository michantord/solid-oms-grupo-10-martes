import java.util.HashMap;
import java.util.Map;

// Registration point: a new customer type is added here, not in DiscountCalculator.
public class DiscountPolicies {
    public static Map<String, DiscountPolicy> defaults() {
        Map<String, DiscountPolicy> policies = new HashMap<>();
        policies.put("REGULAR", new PercentageDiscount(5));
        policies.put("PREMIUM", new PercentageDiscount(10));
        policies.put("VIP", new PercentageDiscount(20));
        return policies;
    }
}
