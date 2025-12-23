import Models.Book;
import Models.BookOrder;
import Models.Order;
import Models.Customer;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("A Silent Voice", "High School", 1400);
        Book book2 = new Book("Weathering with You", "Romance", 1300);
        Book book3 = new Book("Plastic Memories", "Robotics", 1450);

        BookOrder bookOrder1 = new BookOrder(book1, "Subham", 3);
    }
}