package l5.role;

public interface Librarian {
    String getName();
    void orderBook(String title, Supplier supplier);
}