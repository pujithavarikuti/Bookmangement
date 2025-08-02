package Book;
import java.util.List;
import java.util.Scanner;

public class BookView {
    private final Scanner scanner = new Scanner(System.in);
    
    public void displayBooks(List<Book> books) {
        System.out.println("-- Book List --");
        for (Book book : books) {
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("ISBN: " + book.getIsbn());
            System.out.println("--------");
        }
    }
    
    public Book createBook() {
        Book book = new Book();
        System.out.println("-- Enter Book Details --");
        
        System.out.print("Title: ");
        book.setTitle(scanner.nextLine());
        
        System.out.print("Author: ");
        book.setAuthor(scanner.nextLine());
        
        System.out.print("ISBN: ");
        book.setIsbn(scanner.nextLine());
        
        return book;
    }
}
