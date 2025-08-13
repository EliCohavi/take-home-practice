import java.util.*;

public class Library {

    // Fields
    public HashMap<Integer, Book> books = new HashMap<>();
    public HashMap<Integer, Member> members = new HashMap<>();

    // Adders
    public void addBook(int id, Book book) {
        books.put(id, book);
    }
    public void addMember(int id, Member member) {
        members.put(id, member);
    }

    public void checkoutBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        if (book.isAvailable()) {
            member.setCheckedOutBooks(book);
            book.setAvailable(false);
        } else {
            System.out.println("Book is not available.");
        }
    }

    public void returnBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        if (member.getCheckedOutBooks().contains(book)) {
            member.setCheckedOutBooks(book);
        }
    }

    // Listers
    public void listAvailableBooks() {
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }
    public void listMemberBooks(int memberId) {
        System.out.println(members.get(memberId).getCheckedOutBooks());
    }

    @Override
    public String toString() {
        return "Library{" +
                "books=" + books + "\n" +
                ", members=" + members + "\n" +
                '}';
    }
}
