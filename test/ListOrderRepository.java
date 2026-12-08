import java.util.ArrayList;
import java.util.List;

// Alternative OrderRepository used to demonstrate substitution (DIP).
public class ListOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    private int saves;

    public void save(Order order) {
        saves++;
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(order.getId())) {
                orders.set(i, order);
                return;
            }
        }
        orders.add(order);
    }

    public Order find(String id) {
        for (Order order : orders) {
            if (order.getId().equals(id)) return order;
        }
        return null;
    }

    public int getSaves() { return saves; }
}
