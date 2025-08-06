import java.util.*;

class Book {
    String title;
    String author;
    int publicationYear;
    double rating;

    public Book(String title, String author, int publicationYear, double rating) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.rating = rating;
    }

    public String toString() {
        return "\"" + title + "\" - " + author + " (" + publicationYear + ") - " + rating;
    }
}

class BookComparator implements Comparator<Book> {
    public int compare(Book b1, Book b2) {
        // 1. Müəllifin soyadına görə
        int authorCompare = b1.author.compareTo(b2.author);
        if (authorCompare != 0) {
            return authorCompare;
        }

        // 2. Nəşr ilinə görə
        int yearCompare = Integer.compare(b1.publicationYear, b2.publicationYear);
        if (yearCompare != 0) {
            return yearCompare;
        }

        // 3. Reytinqə görə
        int ratingCompare = Double.compare(b1.rating, b2.rating);
        if (ratingCompare != 0) {
            return ratingCompare;
        }

        // 4. Başlığa görə
        return b1.title.compareTo(b2.title);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book("Java Kitabı", "Əli Əliyev", 2020, 4.5));
        books.add(new Book("Python Dərsləri", "Ayşə Həsənova", 2019, 4.8));
        books.add(new Book("Web Dizayn", "Əli Əliyev", 2020, 4.2));
        books.add(new Book("Mobil Proqramlaşdırma", "Əli Əliyev", 2021, 4.7));
        books.add(new Book("Verilənlər Bazası", "Rəşad Quliyev", 2018, 4.3));
        books.add(new Book("İnternetə Giriş", "Ayşə Həsənova", 2019, 4.8));
        books.add(new Book("HTML CSS", "Əli Əliyev", 2020, 4.5));

        System.out.println("=== Başlanğıc siyahı ===");
        for (Book b : books) {
            System.out.println(b);
        }

        // Mürəkkəb komparator ilə sırala
        Collections.sort(books, new BookComparator());

        System.out.println("\n=== Mürəkkəb sıralama ===");
        System.out.println("1. Müəllifə görə");
        System.out.println("2. Nəşr ilinə görə");
        System.out.println("3. Reytinqə görə");
        System.out.println("4. Başlığa görə\n");

        for (Book b : books) {
            System.out.println(b);
        }
    }
}