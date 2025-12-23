import Models.Books;
import Models.Genre;

import java.awt.print.Book;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
//        Genre
        Genre g1 = new Genre("Fiction", "Best");
        Genre g2 = new Genre("Biography", "Needs work");

        ArrayList<Books> booksArrayList = new ArrayList<Books>();
//        Book
        Books b1 = new Books("A Silent Voice", "Ram Shah", g1, "Very nice", 2990, true);
        //b1.getBookDetails();

        booksArrayList.add(b1);

        Books b2 = new Books("nepali book","mr nepal",g2,"excellent",4000,true);

        booksArrayList.add(b2);

        System.out.println(booksArrayList.get(1).getName());
        System.out.println(booksArrayList.get(0).getPrice());
//        book order
//        BookOrders bookOrders1 = new BookOrders(1, b1, 3);
//        ArrayList<BookOrders> bookOrderList1 = new ArrayList<>
//        bookOrderList1.add(bookOrders1);
//        Order
//        Orders o1 = new Order(1, "First Order", bookOrderList1)
//        o1.getBill();
//        files : BookOrders.java, Orders.java, Main.java.
//        Orders : class Orders, public Orders,
    }
}
//Order, ID, Remarks, bookOrder, Book order, ID, book, Quantity. bookOrder = Book Order, book = Books.java.