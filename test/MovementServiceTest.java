public class MovementServiceTest {

    public static void main(String[] args) {

        MovementService service = new MovementService();

        service.setOpeningStock("SKU-001", "WH-A", 50);

        // Test 1: Normal movements
        System.out.println(service.applyMovement(
            new StockMovement("T1", "SKU-001", "in", 20, "WH-A")));

        System.out.println(service.applyMovement(
            new StockMovement("T2", "SKU-001", "out", 10, "WH-A")));

        // Test 2: Missing direction
        System.out.println(service.applyMovement(
            new StockMovement("T3", "SKU-001", "", 10, "WH-A")));

        // Test 3: Insufficient stock
        System.out.println(service.applyMovement(
            new StockMovement("T4", "SKU-001", "out", 100, "WH-A")));

        service.displayStock();
    }
}