package Models;

import java.util.ArrayList;

public class Order extends BookOrders{
    ArrayList<BookOrders> bookOrders;

    public Order(ArrayList<Book> book, int qty, ArrayList<BookOrders> bookOrders) {
        super(book, qty);
        this.bookOrders = bookOrders;
    }

    public ArrayList<BookOrders> getBookOrders() {
        return bookOrders;
    }

    public void setBookOrders(ArrayList<BookOrders> bookOrders) {
        this.bookOrders = bookOrders;
    }
}