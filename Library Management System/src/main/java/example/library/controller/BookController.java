package example.library.controller;

import example.library.model.Book;
import example.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping(consumes = "application/json")
    public Book addBook(@RequestBody Book book) {
        return book;
    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }

    @PutMapping("/{id}/issue")
    public String issueBook(@PathVariable int id) {
        return bookService.issueBook(id) ? "Book issued" : "Book not found";
    }

    @PutMapping("/{id}/return")
    public String returnBook(@PathVariable int id) {
        return bookService.returnBook(id) ? "Book returned" : "Book not found";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return bookService.deleteBook(id) ? "Book deleted" : "Book not found";
    }
}
