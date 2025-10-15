package springboot.exemple.Controllers;

import springboot.exemple.Model.entites.User;
import springboot.exemple.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> users(){
        return userService.listAllUsers();
    }
    @GetMapping("/search")
    public ResponseEntity<User> findUserByEmail(@RequestParam String email){
        User user = userService.getUserByEmail(email);

        if (user != null) {
            return new ResponseEntity<>(user, HttpStatus.OK); // 200 OK
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 Not Found
        }
    }
    @PostMapping
    public void addUser(@RequestBody User user){
        userService.cadastroUser(user);
    }


}
