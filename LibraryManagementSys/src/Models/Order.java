package Models;

import java.util.List;

public class Order {
    private int quantity;
    private List<BookOrder> bookOrders;

    public String getBill() {
        double total = 0;
        for (BookOrder bookOrder : bookOrders) {
            int qty = bookOrder.getQuantity();
            double price = bookOrder.getBook().getPrice();
            double amount = qty * price;
            total += amount;
        }
        String billMessage = "Total: " + total;
        return billMessage;
    }

}