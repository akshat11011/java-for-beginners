public class LibraryDemo {
    public static void main(String[] args) {
        LibraryBook[] books = {
            new LibraryBook("Science Stories"),
            new LibraryBook("Maths Puzzles"),
            new LibraryBook("World Atlas")
        };

        books[0].borrow();
        books[1].borrow();
        books[1].borrow(); // already borrowed
        books[0].giveBack();

        System.out.println("Available:");
        for (LibraryBook book : books) {
            if (book.isAvailable()) {
                System.out.println("- " + book.getTitle());
            }
        }
    }
}

class LibraryBook {
    private String title;
    private boolean available = true;

    LibraryBook(String title) {
        this.title = title;
    }

    void borrow() {
        if (available) {
            available = false;
            System.out.println("Borrowed " + title);
        } else {
            System.out.println(title + " is already borrowed");
        }
    }

    void giveBack() { // "return" is a Java keyword, so we need another name
        available = true;
        System.out.println("Returned " + title);
    }

    boolean isAvailable() {
        return available;
    }

    String getTitle() {
        return title;
    }
}
