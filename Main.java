package Book;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookController controller = new BookController();
        Scanner scanner = new Scanner(System.in);
        
        boolean running = true;
        
        while (running) {
            System.out.println("\n--- Book Management Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline
            
            switch (choice) {
                case 1:
                    controller.createBook();
                    break;
                case 2:
                    controller.displayBooks();
                    break;
                case 3:
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Please enter a valid choice (1-3).");
            }
        }
        
        scanner.close();
    }
}