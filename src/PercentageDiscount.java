public class PercentageDiscount implements DiscountPolicy {
    private final int percentage;

    public PercentageDiscount(int percentage) { this.percentage = percentage; }

    public long apply(long totalCents) {
        return totalCents - totalCents * percentage / 100;
    }
}
