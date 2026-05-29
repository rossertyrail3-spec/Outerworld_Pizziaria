
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {
        try {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
            String fileName = "receipts/" + now.format(formatter) + ".txt";

            FileWriter writer = new FileWriter(fileName, false);

            writer.write("PIZZA-licious Receipt\n");
            writer.write("Date: " + now.format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")) + "\n");
            writer.write(order.toString());

            writer.close();

            System.out.println("Receipt saved to: " + fileName);

        }catch (IOException e) {
            System.out.println("Error saving receipt: " + e.getMessage());
        }

        }
    }