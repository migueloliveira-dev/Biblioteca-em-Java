package springboot.exemple.Model.entites;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity//para dizer que deve criar esapço no banco de dados
public class Loan {

    @Id//serve para criar id de identificação
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private LocalDate loanDate;
    private LocalDate ReturnDate;

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }
    public LocalDate getLoanDate() {
        return loanDate;
    }
    public void setReturnDate(LocalDate returnDate) {
        this.ReturnDate = returnDate;
    }
    public LocalDate getReturnDate() {
        return ReturnDate;
    }

    public Loan() {}

    public Loan(User user, Book book) {
        this.user = user;
        this.book = book;
    }
}
