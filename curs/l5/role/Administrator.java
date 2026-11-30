package l5.role;

public interface Administrator {
    String getName();
    void giveBook(String title, Reader reader);
    void overdueNotification(Reader reader);
}
