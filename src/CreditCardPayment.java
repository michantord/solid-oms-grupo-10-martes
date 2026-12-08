/** Cobro inmediato: cobra el total en el momento. */
public class CreditCardPayment extends Payment {
    @Override
    protected long collectNow(long amountCents) { return amountCents; }
}
