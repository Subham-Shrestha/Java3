import Models.*;

public class Main {
    public static void main(String[] args) {
        Genre g1 = new Genre("Sci-Fi");
        Genre g2 = new Genre("Fantasy");
        Genre g3 = new Genre("Mystery");
        Genre g4 = new Genre("Course Book");
        Book b1 = new Book(g1.genre, "Fahrenheit 451", "Ray Bradbury", "Everything about the fahrenheit lol.");
        Book b2 = new Book(g2.genre, "The Chronicles of Narnia", "J.R.R. Tolkien", "Fantasy everywhere.");
        Book b3 = new Book(g3.genre, "The Hound of the Baskervilles", "Conan Doyle", "Everything mystery here.");
        Book b4 = new Book(g4.genre, "English", "Ram Shah","All you need to learn English.");

        System.out.println(b1.getName() + " is the name of the book.");
        System.out.println(b1.getGenre() + " is the genre of the book.");
        System.out.println(b1.getAuthor() + " is the author of the book.");
        System.out.println(b1.getDescription() + " is the description of the book.");

        System.out.println(b2.getName() + " is the name of the book.");
        System.out.println(b2.getGenre() + " is the genre of the book.");
        System.out.println(b2.getAuthor() + " is the author of the book.");
        System.out.println(b2.getDescription() + " is the description of the book.");

        System.out.println(b3.getName() + " is the name of the book.");
        System.out.println(b3.getGenre() + " is the genre of the book.");
        System.out.println(b3.getAuthor() + " is the author of the book.");
        System.out.println(b3.getDescription() + " is the description of the book.");

        System.out.println(b4.getName() + " is the name of the book.");
        System.out.println(b4.getGenre() + " is the genre of the book.");
        System.out.println(b4.getAuthor() + " is the author of the book.");
        System.out.println(b4.getDescription() + " is the description of the book.");
    }
}