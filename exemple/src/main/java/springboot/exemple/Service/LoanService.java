package springboot.exemple.Service;

import springboot.exemple.Model.entites.Book;
import springboot.exemple.Model.entites.Loan;
import springboot.exemple.Model.entites.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springboot.exemple.repositories.LoanRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class LoanService {

    @Autowired
    LoanRepository loanRepository;

    public List<Loan> findByUser(User user){
        return loanRepository.findByUser_Id(user.getId());//tenho que chamar o loan minusculo porque a interdace foi atribuida à variável.
    }
    public List<Loan> findByBook_Id(Book book){
        return loanRepository.findByBook_Id(book.getId());
    }
    public void newLoan(Loan loan){
        loanRepository.save(loan);
    }
    public void verifyIfIsBorrowed(Book book, Loan loan){
        if(!book.isBorrowed()){
            book.setBorrowed(true);
            loanRepository.save(loan);
        }
        else {
            throw new IllegalStateException("Book is borrowed");
        }
    }

   public void loanDate(Book book, Loan loan){//passo sempre como parametro aquilo que vai ser usado de classes
        loan.setLoanDate(LocalDate.now());
        book.setBorrowed(true);//mudo estado do livro para Borrowed TRUE(emprestado)
        loanRepository.save(loan);
   }
   public void returnDate(Book book, Loan loan){
        loan.setReturnDate(LocalDate.now());//aqui mudo a data de retorno para now=agora
        book.setBorrowed(false);//book quem marca como borrowed ou nao, nao o Loan!
        loanRepository.save(loan);//salva no loan para marcar que o book ja nao está emprestado
   }

   public List<Loan> getLoansByUser(Long userID){
        return loanRepository.findByUser_Id(userID);
   }
   public void deleteLoan(Long loanId){
       Loan loan = loanRepository.findById(loanId)
               .orElseThrow(() -> new IllegalStateException("Empréstimo não encontrado."));
       if (loan.getReturnDate() == null) {
           throw new IllegalStateException("O livro ainda está emprestado. Registre a devolução antes de deletar o registro.");
       }
       loanRepository.delete(loan);

   }
}
