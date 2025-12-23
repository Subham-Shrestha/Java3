package Models;

public class Books {
    String name;
    String author;
    Genre genre;
    String descriptions;
    int price;
    boolean inDiscount;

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

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getDescriptions() {
        return descriptions;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public boolean isInDiscount() {
        return inDiscount;
    }

    public void setInDiscount(boolean inDiscount) {
        this.inDiscount = inDiscount;
    }

    public Books(String name, String author, Genre genre, String descriptions, int price, boolean inDiscount) {
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.descriptions = descriptions;
        this.price = price;
        this.inDiscount = inDiscount;
    }

    public String getBookDetails(){
        String details = "The book is " + this.name + " written by " + this.author + "." + this.descriptions + "The price is " + this.price + ". The discount is " + this.inDiscount;
        return details;
    }
}
