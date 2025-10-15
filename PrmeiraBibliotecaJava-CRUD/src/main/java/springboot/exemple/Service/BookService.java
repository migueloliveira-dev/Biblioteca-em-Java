package springboot.exemple.Service;

import springboot.exemple.Model.entites.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.exemple.repositories.BookRepository;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository; //serve para dizer que vou usar a class interface ou seja, seus metodos(composição)

    public List<Book> listAllBooks() {
        return bookRepository.findAll();//=> aqui retorno todos os livros retornando o metodo da minha interface
    }

    public List<Book> listBooksByPartialTitle(String partialTitle) {
        return bookRepository.findByTitleContaining(partialTitle);
    }

    public List<Book> listBooksByAuthor(String partialAuthor) {

        return bookRepository.findByAuthor(partialAuthor);
    }
    public void borrowedBook(Book book){
        book.setBorrowed(true);
        bookRepository.save(book);//alem de alterar, salvo o novo estado do BOOK
    }

    public Book addBook(Book book){
      return bookRepository.save(book);//metodo que altera e adiciona ou remove valores, sempre VOID
    }
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Livro não encontrado"));
    }

}


