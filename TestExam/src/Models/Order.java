package Models;

import java.util.ArrayList;

public class Order extends BookOrder{
    ArrayList<BookOrder> bookOrders;

    public Order(ArrayList<Book> book, int qty, ArrayList<BookOrder> bookOrders) {
        super(book, qty);
        this.bookOrders = bookOrders;
    }

    public ArrayList<BookOrder> getBookOrders() {
        return bookOrders;
    }

    public void setBookOrders(ArrayList<BookOrder> bookOrders) {
        this.bookOrders = bookOrders;
    }
}