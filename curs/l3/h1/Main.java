package l3.h1;

public class Main {
    public static void main(String[] args) {
        Author author = new Author("Достоевский Фёдор Михайлович");
        Book book = new Book("Преступление и наказание", author, 672, 1866);
        
        System.out.println(author);
        System.out.println(book);
        book.toRead(300, 200);
        
        User user1 =new User("Фёдор", "Достоевский", "dostoevsky@example.com");
        User user2 =new User("Лев", "Толстой", "tolstoy@example.com");
        User user3 =new User("Антон", "Чехов", "chekhov@example.com");
        User.printTotalOnline();
    }
}
