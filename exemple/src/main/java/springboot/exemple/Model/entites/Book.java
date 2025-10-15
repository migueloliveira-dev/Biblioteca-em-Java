package springboot.exemple.Model.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;


    private boolean borrowed = false;

    public Book(){}

    public Book(String title, String author){
        this.title = title;
        this.author = author;

    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public boolean isBorrowed(){
        return borrowed;
    }
    public void setBorrowed(boolean borrowed){
        this.borrowed = borrowed;
    }
    public Long getId(){
        return id;
    }

}
