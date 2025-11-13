import java.util.ArrayList;

public class Library {
    private ArrayList<book> books = new ArrayList<>();

  
    public void addBook(book booke) {
        books.add(booke);
    }


    public void removeBook(String isbn) {
        books.removeIf(booke -> booke.getISBN().equals(isbn));
    }

 
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (book b : books) {
            System.out.println(b);
        }
    }

    public void checkoutBook(String isbn) {
        for (book b : books) {
            if (b.getISBN().equals(isbn)) {
                b.checkout();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(String isbn) {
        for (book b : books) {
            if (b.getISBN().equals(isbn)) {
                b.returnBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }
}
