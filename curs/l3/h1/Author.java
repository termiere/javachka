package l3.h1;

public class Author {
    private final String name;
    public Author() {
        this.name = "unknown";
    }

    public Author(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Автор: " + this.name;
    }
}
