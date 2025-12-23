package Models;

public class Book extends Genre{
    String name;
    String author;
    String description;
    String genre;

    public Book(String genre, String name, String author, String description, String genre1) {
        super(genre);
        this.name = name;
        this.author = author;
        this.description = description;
        this.genre = genre1;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String getGenre() {
        return genre;
    }

    @Override
    public void setGenre(String genre) {
        this.genre = genre;
    }
}