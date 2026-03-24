package se.yrgo;

import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

public class Main {

    public static EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseConfig");

    public static void main(String[] args) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // Uppgift 1

        Author author1 = new Author("J.R.R. Tolkien", "England");
        Author author2 = new Author("Suzanne Collins", "USA");
        Author author3 = new Author("Frank Herbert", "USA");

        Book book1 = new Book("Eragon", "Fantasy", 2003);
        Book book2 = new Book("The Lord of the Rings", "Fantasy", 1954);
        Book book3 = new Book("The Hunger Games", "Dystopia", 2008);
        Book book4 = new Book("Dune", "Science Fiction", 1965);
        Book book5 = new Book("The Road", "Post-Apocalyptic", 2006);


        author1.addBookToAuthor(book1);
        author1.addBookToAuthor(book2);
        author2.addBookToAuthor(book3);
        author2.addBookToAuthor(book4);
        author3.addBookToAuthor(book5);

        Reader reader1 = new Reader("Nahid Vafaie", "nahid.vafaie@educ.goteborg.se");
        Reader reader2 = new Reader("Marcus Lindqvist", "marcus.lindqvist@gmail.com");
        Reader reader3 = new Reader("Aisha Ndiaye", "aisha.ndiaye@gmail.com");

        List<Reader> theReaders = List.of(reader1, reader2, reader3);
        for (Reader r : theReaders) {
            book1.addReaderToBook(r);
            book2.addReaderToBook(r);
            book3.addReaderToBook(r);
            book4.addReaderToBook(r);
            book5.addReaderToBook(r);
        }

        em.persist(author1);
        em.persist(author2);
        em.persist(author3);

        em.persist(reader1);
        em.persist(reader2);
        em.persist(reader3);


        // Uppgift 2

        Author author = em.createQuery("SELECT a from Author a where a.name = :name", Author.class)
                .setParameter("name", "J.R.R. Tolkien")
                .getSingleResult();

        Set<Book> booksByAuthor = author.getBooks();

        // Uppgift 3
        Book targetBook = book1; // Example: "Eragon"

        List<Reader> readersOfTargetBook = em.createQuery(
                        "SELECT r FROM Reader r WHERE :b MEMBER OF r.booksReadByReader", Reader.class)
                .setParameter("b", targetBook)
                .getResultList();

        System.out.println("Uppgift 3");
        System.out.println("The book \"" + targetBook.getTitle() + "\" has been read by the following " + readersOfTargetBook.size() + " people:");

        for (Reader r : readersOfTargetBook) {
            System.out.println(" - " + r.getName());
        }
        System.out.println();

        // Uppgift 4

        List<Author> authors = em.createQuery(
                        "SELECT DISTINCT a from Author a join a.booksByAuthor b join b.readersOfBook r", Author.class)
                .getResultList();

        System.out.println("Uppgift 4: ");
        for (Author a : authors) {
            System.out.println(a);
        }
        System.out.println();

        // Uppgift 5

        List<Object[]> amountOfBooksByAuthor = em.createQuery(
                        "SELECT a.name, COUNT(b) FROM Author a JOIN a.booksByAuthor b GROUP BY a.name", Object[].class)
                .getResultList();

        System.out.println("Uppgift 5: ");
        for (Object[] o : amountOfBooksByAuthor) {
            System.out.println("Author: " + o[0] + " - Books Written: " + o[1]);
        }
        System.out.println();

        // Uppgift 6

        List<Book> booksByGenre = em.createNamedQuery("searchByGenre", Book.class)
                .setParameter("genre", "Science Fiction")
                .getResultList();

        System.out.println("Uppgift 6: ");
        for (Book b : booksByGenre) {
            System.out.println(b);
        }
        System.out.println();

        tx.commit();
        em.close();
    }
}