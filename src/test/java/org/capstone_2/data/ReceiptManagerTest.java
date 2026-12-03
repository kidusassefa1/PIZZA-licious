package org.capstone_2.data;
import org.capstone_2.menu.Menu;
import org.capstone_2.models.Drink;
import org.capstone_2.models.Order;
import org.capstone_2.models.signaturePizzas.MargheritaPizza;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptManagerTest {

    private Menu menu;
    private Order order;

    @BeforeEach
    void setUp() {
        menu = new Menu();
        order = new Order();

        order.addItem(new MargheritaPizza(menu));
        order.addItem(new Drink(menu.getDrinkSize("Large"), "Coke"));
    }

    @Test
    void testSaveReceipt() throws IOException {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String before = LocalDateTime.now().format(formatter);

        ReceiptManager.saveReceipt(order);

        String after = LocalDateTime.now().format(formatter);

        File receipt = new File("receipts/" + after + ".txt");

        if (!receipt.exists()) {
            receipt = new File("receipts/" + before + ".txt");
        }

        assertTrue(receipt.exists());

        String content = Files.readString(receipt.toPath());

        assertTrue(content.contains("Coke"));
        assertTrue(content.contains("Mozzarella"));
        assertTrue(content.contains("16.50"));

        assertEquals(order.getDetails(), content);
    }
}