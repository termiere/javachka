package l3.h1;

public class User {
    private String name;
    private String surname;
    private String email;
    private static int totalOnline;
    
    public User() {
        this.name = "unknown";
        this.surname = "unknown";
        this.email = "none";
    }

    public User(String name, String surname, String email) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        totalOnline++;
    }

    public static void printTotalOnline() {
        System.out.println("Пользователей онлайн: " + totalOnline);
    }
}
