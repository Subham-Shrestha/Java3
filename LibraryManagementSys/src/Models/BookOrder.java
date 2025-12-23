package Models;

import java.util.List;

public class BookOrder {
    private List<Book> books;
    private List<Customer> customers;
    private int quantity;
    private Book book;

    public BookOrder(List<Book> books, List<Customer> customers, int quantity, Book book) {
        this.books = books;
        this.customers = customers;
        this.quantity = quantity;
        this.book = book;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}