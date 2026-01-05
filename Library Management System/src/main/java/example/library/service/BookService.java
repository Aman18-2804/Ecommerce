package example.library.service;
import example.library.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> searchByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    public boolean issueBook(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .map(b -> {
                    b.setIssued(true);
                    return true;
                }).orElse(false);
    }

    public boolean returnBook(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .map(b -> {
                    b.setIssued(false);
                    return true;
                }).orElse(false);
    }

    public boolean deleteBook(int id) {
        return books.removeIf(b -> b.getId() == id);
    }
}
