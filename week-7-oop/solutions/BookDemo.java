public class BookDemo {
    public static void main(String[] args) {
        Book first = new Book("Malgudi Days", "R. K. Narayan", 250);
        Book second = new Book("My Java Notes", "Asha", 40);
        first.print();
        second.print();
    }
}

class Book {
    String title;
    String author;
    int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    void print() {
        System.out.println(title + " by " + author + ", " + pages + " pages");
    }
}
