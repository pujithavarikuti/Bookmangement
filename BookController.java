package Book;
import java.util.ArrayList;
import java.util.List;

public class BookController {
    private final List<Book> books;
    private final BookView bookView;
    
    public BookController() {
        books = new ArrayList<>();
        bookView = new BookView();
    }
    
    public void addBook(Book book) {
        books.add(book);
    }
    
    public void displayBooks() {
        bookView.displayBooks(books);
    }
    
    public void createBook() {
        Book book = bookView.createBook();
        addBook(book);
        System.out.println("Book added successfully!");
    }
}
