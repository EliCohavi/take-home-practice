import java.util.*;

public class Member {

    // Fields
    public int id;
    public String name;
    public List<Book> checkedOutBooks;

    // Constructor
    public Member(int id, String name) {
        this.id = id;
        this.name = name;
        this.checkedOutBooks = new ArrayList<>();
    }

    // Getters
    public int  getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public List<Book> getCheckedOutBooks() {
        return checkedOutBooks;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setCheckedOutBooks(Book book) {
        if (this.checkedOutBooks.contains(book)) {
            this.checkedOutBooks.remove(book);
        } else {
            this.checkedOutBooks.add(book);
        }
    }

    // toString
    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", checkedOutBooks=" + checkedOutBooks +
                '}';
    }


}
