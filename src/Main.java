
public class Main {
    public static void main(String[] args) throws Exception {
        Book[] books = new Book[3];

        Book book1 = new Book("java", "James", 100);
        Book book2 = new Book("Python", "Guido", 120);
        Book book3 = new Book("C++", "Bjarne", 150);

        books[0] = book1;
        books[1] = book2;
        books[2] = book3;

        System.out.println("-----LIST OF BOOK-----");
        for (int i = 0; i < books.length; i++) {
            books[i].printInfo();
            System.out.println();
        }
    }
}
