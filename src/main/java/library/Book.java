package library;
/**
 * @author Javier Tejera - 2 DAM
 */
public class Book {
    
    private String isbn, title, author;
    private double price;
    private Library b;

    public Book(String isbn, String title, String author, double price) {      
        this.isbn = b.normalize(isbn); //normalizamos el tipo de dato antes de guardarlo
        this.title = title;
        this.author = author;
        this.price = price;
    }
    
    //Getters and Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
