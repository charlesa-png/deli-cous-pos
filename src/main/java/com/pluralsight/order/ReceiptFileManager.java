package com.pluralsight.order;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {

    public void saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String filename = "receipts/" + now.format(formatter) + ".txt";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("=== Ama's Deli-cous Deli ===\n");
            writer.write(order.toString());
            writer.write("Total: $" + order.getTotal() + "\n");
            writer.write("\n\n === (: Thank you, come again! :) === \n");
        } catch (IOException e) {
            System.out.println("Error saving receipt");
        }
    }
}