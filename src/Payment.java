/**
 * Contrato de una modalidad de pago.
 *
 * pay(amountCents) registra el pago de un pedido y devuelve el monto cobrado
 * INMEDIATAMENTE, en centavos.
 *
 * Precondición:  amountCents > 0 (el total ya incluye el descuento).
 * Postcondición: 0 <= cobrado <= amountCents. Cobrar 0 es válido y significa
 *                que el pago se difiere: el saldo (amountCents - cobrado)
 *                queda pendiente y NO se pierde ni se da por pagado.
 *                Nunca se cobra más que el total ni un valor negativo.
 *
 * El contrato se hace cumplir en pay() (final); cada modalidad solo decide en
 * collectNow() cuánto cobra ahora. Así ninguna subclase puede debilitar la
 * postcondición y los consumidores pueden confiar en ella sin conocer el tipo
 * concreto.
 */
public abstract class Payment {

    public final long pay(long amountCents) {
        if (amountCents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        long collected = collectNow(amountCents);
        if (collected < 0 || collected > amountCents) {
            throw new IllegalStateException(
                "Payment contract violated: collected " + collected
                + " for amount " + amountCents);
        }
        return collected;
    }

    /** Monto cobrado ahora, entre 0 y amountCents (ambos incluidos). */
    protected abstract long collectNow(long amountCents);
}
