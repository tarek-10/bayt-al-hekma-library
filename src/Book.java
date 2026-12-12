public class Book extends LibraryItem {
    private final String author;

    public Book(int id, String title, String author) {
        super(id, title, 0.50);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be null or blank");
        }
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }

    @Override
    public String getType() {
        return "Book";
    }
}
