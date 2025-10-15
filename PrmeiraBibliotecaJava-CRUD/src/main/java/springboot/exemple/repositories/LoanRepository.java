package springboot.exemple.repositories;

import springboot.exemple.Model.entites.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan,Long> {

    List<Loan> findByUser_Id(Long id);
    List<Loan> findByBook_Id(Long id);


}
