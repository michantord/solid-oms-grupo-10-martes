public interface OrderRepository {
    // Stores the order; a later save with the same id replaces it.
    void save(Order order);

    // Returns the stored order with that id, or null if none exists.
    Order find(String id);
}
