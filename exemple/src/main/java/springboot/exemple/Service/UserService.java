package springboot.exemple.Service;

import springboot.exemple.Model.entites.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import springboot.exemple.repositories.BookRepository;
import springboot.exemple.repositories.LoanRepository;
import springboot.exemple.repositories.UserRepository;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private LoanRepository loanRepository;

    //metodo de verificação de usuario
    public void cadastroUser(User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());//tipo a variavel como User(objeto) e uso o metodo de verificação de email para ver se ja existe e armazendo esse valor dentro dela

        if (existingUser == null) {
            userRepository.save(user);
        } else if (existingUser != null) {
            throw new DuplicateKeyException("Email já cadastrado");
        }
    }

    public List<User> listAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
