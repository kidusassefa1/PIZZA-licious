package org.capstone_2.data;

import org.capstone_2.models.Order;

import javax.swing.text.DateFormatter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    private static BufferedWriter bufwriter;
    private static final String folderName = "receipts/";

    private ReceiptManager() {

    }

    public static void saveReceipt(Order order) {
        try {
            String fileName = "" + folderName + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
            bufwriter = new BufferedWriter(new FileWriter(fileName));
            bufwriter.write(order.getDetails());
            bufwriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
