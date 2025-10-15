package springboot.exemple.Controllers;

import springboot.exemple.Model.entites.Book;
import springboot.exemple.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.listAllBooks();
    }
    @GetMapping("/searchBooks")
    public List<Book> searchBooks(@RequestParam String title){
        return bookService.listBooksByPartialTitle(title);
    }

    @GetMapping("/searchAuthors")
    public List<Book> listByAuthor(@RequestParam String author){
        return bookService.listBooksByAuthor(author);
    }
    @PostMapping
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.getBookById(id);
    }
    @PatchMapping("/{id}/borrow")
    public Book borrowBook(@PathVariable Long id){
        Book book = bookService.getBookById(id);
        bookService.borrowedBook(book);
        return book;
    }

}
