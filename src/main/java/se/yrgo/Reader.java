package se.yrgo;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Reader {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private String email;

    @ManyToMany(mappedBy = "readersOfBook")
    private Set<Book> booksReadByReader;

    public Reader() {}

    public Reader(String name, String email) {
        this.name = name;
        this.email = email;
        this.booksReadByReader = new HashSet<>();
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Set<Book> getBooks() { return booksReadByReader; }

    public void setBooks(Set<Book> books) { this.booksReadByReader = books; }

    @Override
    public String toString() {
        return "Reader{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
