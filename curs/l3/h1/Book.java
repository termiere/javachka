package l3.h1;

public class Book {
    private final String title;
    private final Author author;
    private final int pageCount;
    private final int year;

    public Book() {
        this.title = "unknown";
        this.author = new Author();
        this.pageCount = 0;
        this.year = 0;
    }

    public Book(String title, Author author, int pageCount, int year) {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
        this.year = year;
    }

    public String getTitle() {
        return this.title;
    }

    @Override
    public String toString() {
        return "Название: '" + this.title + "', " + author + ", Год: " + this.year + ", Страниц: " + this.pageCount;
    }

    public void toRead(int wordsOnPage, int wordsPerMinute) {
        if (wordsOnPage < 0 || wordsPerMinute < 0) {
            throw new IllegalArgumentException("wordsOnPage > 0! wordsPerMinute > 0!");
        }

        int res = (wordsOnPage * this.pageCount) / wordsPerMinute;
        int hours = res / 60;
        int minutes = res % 60;
        System.out.println("Времени на прочтение: ~" + hours + "ч. " + minutes + "м.");
    }
}
