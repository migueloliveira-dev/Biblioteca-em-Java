package springboot.exemple.Controllers;

import springboot.exemple.Model.entites.Loan;
import springboot.exemple.Service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping
    public void addLoan(@RequestBody Loan loan){
        loanService.newLoan(loan);
    }
    @GetMapping("/user/{userID}")
    public List<Loan> getLoansByUser(@PathVariable Long userID){
        return loanService.getLoansByUser(userID);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id){
        loanService.deleteLoan(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
