package org.capstone_2.data;

import org.capstone_2.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    private static final String folderName = "receipts/";

    private ReceiptManager() {

    }

    public static void saveReceipt(Order order) {
        try {
            File file = new File(folderName);
            if (!file.exists()) {
                file.mkdirs();
            }
            String fileName = folderName + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
            BufferedWriter bufwriter = new BufferedWriter(new FileWriter(fileName));
            bufwriter.write(order.getDetails());
            bufwriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
