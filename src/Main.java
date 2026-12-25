import java.io.BufferedReader;
import java.io.FileReader;

public class Main {

    public static void main(String[] args) throws Exception {

        MovementService service = new MovementService();

        try (BufferedReader br = new BufferedReader(
                new FileReader("data/opening-stock.csv"))) {

            br.readLine(); // Skip header

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                service.setOpeningStock(
                    data[0],
                    data[1],
                    Integer.parseInt(data[2])
                );
            }
        }

        try (BufferedReader br = new BufferedReader(
        new FileReader("data/practice-data.csv"))) {

    br.readLine();

    String line;

    while ((line = br.readLine()) != null) {

        String[] data = line.split(",");

        StockMovement movement = new StockMovement(
            data[0],
            data[1],
            data[2],
            Integer.parseInt(data[3]),
            data[4]
        );

        System.out.println(
            movement.movementId + ": " +
            service.applyMovement(movement)
        );
    }
}
        service.displayStock();
    }
}