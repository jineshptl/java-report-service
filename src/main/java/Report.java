import java.io.IOException;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

public class Report {
    record Sale(String item, int quantity, int price) {}

    public static void main(String[] args) throws IOException {
        // Fake data
        var sales = List.of(
            new Sale("keyboard", 2, 50),
            new Sale("monitor", 1, 200));

        int total = 0;
        try (var csv = new CSVPrinter(System.out, CSVFormat.DEFAULT)) {
            csv.printRecord("item", "quantity", "total");
            for (var sale : sales) {
                int amount = sale.quantity() * sale.price();
                total += amount;
                csv.printRecord(sale.item(), sale.quantity(), amount);
            }
            csv.printRecord("all", "", total);
        }
    }
}
