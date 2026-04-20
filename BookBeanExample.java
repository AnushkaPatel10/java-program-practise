// JavaBean class
class Book {
    private String title;
    private String author;
    private double price;

    // Getter and Setter for title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and Setter for author
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    // Getter and Setter for price
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}

// Another class to use the Book bean
public class BookBeanExample {
    public static void main(String[] args) {
        // create object of Book
        Book b = new Book();

        // set values using setter methods
        b.setTitle("Java Programming");
        b.setAuthor("James Gosling");
        b.setPrice(499.99);

        // get and display values using getter methods
        System.out.println("Book Title: " + b.getTitle());
        System.out.println("Book Author: " + b.getAuthor());
        System.out.println("Book Price: " + b.getPrice());
    }
}

