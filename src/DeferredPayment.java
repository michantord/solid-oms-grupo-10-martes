/** Pago diferido: no cobra nada ahora; el total queda pendiente. */
public class DeferredPayment extends Payment {
    @Override
    protected long collectNow(long amountCents) { return 0; }
}
