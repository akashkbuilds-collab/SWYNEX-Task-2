public class StockMovement {
    String movementId;
    String sku;
    String direction;
    int quantity;
    String warehouse;

    public StockMovement(String movementId, String sku,
                         String direction, int quantity,
                         String warehouse) {
        this.movementId = movementId;
        this.sku = sku;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = warehouse;
    }
}