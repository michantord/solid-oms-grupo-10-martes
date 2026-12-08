public interface DiscountPolicy {
    // Returns the final amount in cents after applying the discount.
    long apply(long totalCents);
}
