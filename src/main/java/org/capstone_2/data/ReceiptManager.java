package org.capstone_2.data;

import org.capstone_2.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Provides a static utility for saving order details to timestamped text files in the receipts directory.
 */
public class ReceiptManager {
    private static final String folderName = "receipts/";

    /**
     * Prevents creation of instances of this utility class.
     */
    private ReceiptManager() {

    }

    /**
     * Creates the receipts directory if needed and writes order details to a file named using the current time ({@code yyyyMMdd-HHmmss.txt}).
     *
     * @param order order whose details will be saved
     * @throws RuntimeException if an I/O error occurs while saving the receipt
     */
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
