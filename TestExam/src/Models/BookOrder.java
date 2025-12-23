package Models;

import java.util.ArrayList;

public class BookOrder {
    ArrayList<Book> book;
    int qty;

    public BookOrder(ArrayList<Book> book, int qty) {
        this.book = book;
        this.qty = qty;
    }

    public ArrayList<Book> getBook() {
        return book;
    }

    public void setBook(ArrayList<Book> book) {
        this.book = book;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}