import java.util.HashMap;

public class MovementService {

    private final HashMap<String, Integer> stock = new HashMap<>();

    public void setOpeningStock(String sku, String warehouse, int quantity) {
    if (quantity < 0) {
        throw new IllegalArgumentException("Invalid opening stock");
    }

    stock.put(warehouse + ":" + sku, quantity);
}

    public String applyMovement(StockMovement movement) {

        String key = movement.warehouse + ":" + movement.sku;
        int current = stock.getOrDefault(key, 0);

        if (movement.quantity <= 0) {
            return "Rejected: Invalid quantity";
        }

        if ("in".equalsIgnoreCase(movement.direction)) {

            stock.put(key, Math.addExact(current, movement.quantity));
            return "Inbound successful";

        } else if ("out".equalsIgnoreCase(movement.direction)) {

            if (movement.quantity > current) {
                return "Rejected: Insufficient stock";
            }

            stock.put(key, current - movement.quantity);
            return "Outbound successful";
        }

        return "Rejected: Invalid direction";
    }

    public void displayStock() {
        System.out.println(stock);
    }
}