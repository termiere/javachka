package l5.role;

public interface Reader {
    String getName();
    void takeBook(String title, Administrator admin);
    void returnBook(String title, Administrator admin);
}
