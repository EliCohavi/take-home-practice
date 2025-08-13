import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {

            // Menu Options
            System.out.println("\nMenu:");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Checkout Book");
            System.out.println("4. Return Book");
            System.out.println("5. List Available Books");
            System.out.println("6. List Member’s Books");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            // Scanner input
            int choice = input.nextInt();
            switch (choice) {
                case 1: // Add Book

                    // Inputting fields for Add Book
                    System.out.println("Enter Book ID:");
                    int bookID = input.nextInt();
                    input.nextLine();

                    System.out.println("Enter Book name:");
                    String title = input.nextLine();

                    System.out.println("Enter Book Author:");
                    String author = input.nextLine();

                    System.out.println("Enter year published:");
                    int year = input.nextInt();


                    library.addBook(bookID, new Book(bookID, title, author, year, true));

                    break;

                case 2: // Add Member

                    System.out.println("Enter member ID:");
                    int memberID = input.nextInt();
                    input.nextLine();

                    System.out.println("Enter member name:");
                    String memberName = input.nextLine();

                    library.addMember(memberID, new Member(memberID, memberName));

                    break;

                case 3: // Checkout Book

                    System.out.println("Enter book ID:");
                    bookID = input.nextInt();
                    System.out.println("Enter member ID:");
                    memberID = input.nextInt();

                    break;


                case 4: // Return Book

                    System.out.println("Enter book ID:");
                    bookID = input.nextInt();
                    System.out.println("Enter member ID:");
                    memberID = input.nextInt();
                    break;

                case 5: // List Available Books

                    System.out.println("Available Books:");
                    library.listAvailableBooks();
                    break;

                case 6: // List Member's Books

                    System.out.println("Enter member ID:");
                    memberID = input.nextInt();
                    System.out.println("Member's Books");
                    library.listMemberBooks(memberID);
                    break;

                case 0: // Exit

                    System.out.println("Goodbye!");
                    running = false;
                    System.exit(0);
                    break;

                    default:
                        System.out.println("Invalid input! Try again.");
            }


        }
    }
}
