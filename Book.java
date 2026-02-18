public class Book {
    String title;
    int releaseYear;
    String author;
    int pages;

    public Book(String title, int releaseYear, String author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
        System.out.println("   '" + title + "' (" + author + ", " + releaseYear + " г., " + pages + " стр.)");
    }

    public boolean isBig() {
        return pages > 500;
    }

    public boolean matches(String word) {
        return title.toLowerCase().contains(word.toLowerCase()) || author.toLowerCase().contains(word.toLowerCase());
    }

    public int estimatePrice() {
        int price = 250;
        if (pages * 3 > price) {
            price = pages * 3;
        }
        return price;
    }
}