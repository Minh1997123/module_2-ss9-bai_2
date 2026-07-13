public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.author = author;
        this.title = title;
        this.price = price;
    }

    public void printInfo() {
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.printf("Price: %.1f \n", this.price);
    }
}
