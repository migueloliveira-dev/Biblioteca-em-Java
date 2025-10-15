package springboot.exemple.Model.entites;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class User {

   private String name;
   @Id
   @GeneratedValue
   private Long id;
   private String email;

   @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
   private List<Loan> loans = new ArrayList<>();

   public User() {}

   public User(String name, String email){
       this.name = name;
       this.email = email;
   }

   public String getName() {
       return name;
   }

   public Long getId(){
       return id;
   }

   public String getEmail() {
       return email;
   }

   public void setEmail(String email) {
       this.email = email;
   }

}
