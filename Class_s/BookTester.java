package Class_s;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    public String isbn;
    public String title;
    public String type;
    public double price;

    // constuctor
    public Book(String isbn, String title, String type, double price) {
        this.isbn = isbn;
        this.title = title;
        this.type = type;
        this.price = price;
    }
}
class BookStore {
    ArrayList<Book> books = new ArrayList<Book>();
    
    void addBook(String isbn,String title, String type, double price){
        Book b = new Book(isbn, title, type, price);
        books.add(b);
    }
}

public class BookTester {

    void testConstructor() {
        Book b = new Book("9780134464541",
                "Vulkan Programming Guide", "Programming", 50.78);
        System.out.println(b.isbn);
        System.out.println(b.title);
        System.out.println(b.type);
        System.out.println(b.price);

    }

    public static void main(String[] args) {
        BookTester tester = new BookTester();
        tester.testConstructor();
    }
}
