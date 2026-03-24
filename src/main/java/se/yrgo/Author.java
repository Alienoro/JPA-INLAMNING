package se.yrgo;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private String nationality;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="AUTHOR_ID_FK")
    private Set<Book> booksByAuthor;

    public Author() {}

    public Author(String name, String  nationality) {
        this.name = name;
        this.nationality = nationality;
        this.booksByAuthor = new HashSet<>();
    }

    public void addBookToAuthor(Book book) {
        this.booksByAuthor.add(book);
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getNationality() { return nationality; }

    public void setNationality(String nationality) { this.nationality = nationality; }

    public Set<Book> getBooks() { return booksByAuthor; }

    public void setBooks(Set<Book> books) { this.booksByAuthor = books; }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}
