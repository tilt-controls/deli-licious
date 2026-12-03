package com.pluralsight.data;
import com.pluralsight.model.Chips;
import com.pluralsight.model.Drink;
import com.pluralsight.model.Order;
import com.pluralsight.model.Sandwich;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;


public class ReceiptWriter {
    public void saveReceipt(Order order) {
        try {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
            String formattedDate = now.format(formatter);
            BufferedWriter writer = new BufferedWriter(new FileWriter("receipts/" + formattedDate + ".txt"));
            writer.write("=== Receipt ===");
            writer.newLine();
            writer.write(formattedDate);
            writer.newLine();
            for (Sandwich sandwich : order.getSandwiches()) {
                writer.write(sandwich.toString());
                writer.newLine();
            }writer.newLine();
            for (Chips chips : order.getChips()) {
                writer.write(chips.toString());
                writer.newLine();
            } writer.newLine();
            for  (Drink drink : order.getDrinks()) {
                writer.write(drink.toString());
                writer.newLine();
            }writer.newLine();
            writer.write("Total: $" + order.calculateTotal());
            writer.newLine();
            writer.write("===============================");
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
