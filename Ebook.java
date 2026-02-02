public class Ebook extends Book {
    private String fileFormat;

    public Ebook(String title, String author, int pageLength, double price, String fileFormat) {
        super(title, author, pageLength, price);
        this.fileFormat = fileFormat;

    }

    public Ebook(String title, String author, int pageLength, String fileFormat) {
        super(title, author, pageLength);
        this.fileFormat = fileFormat;
        getPrice();
    }

    public String getFileFormat() {
        return fileFormat;
    }

    @Override
    public String toString() {
        return super.toString() + "[" + getFileFormat() + "]";
    }

}
