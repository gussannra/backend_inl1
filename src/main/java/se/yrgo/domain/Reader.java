package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Reader {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String readerId;
    private String name;
    private String email;

    // We have a Many-To-Many relation with Book
    // Book owns this relationship
    @ManyToMany(mappedBy = "readers")
    private Set<Book> books;

    public Reader() {

    }

    public Reader(String readerId, String name, String email) {
        this.readerId = readerId;
        this.name = name;
        this.email = email;
        this.books = new HashSet<>();
    }

    public void addBooks(Book book) {
        this.books.add(book);
        book.getReaders().add(this);
    }

    public Set<Book> getBooks() {
        return this.books;
    }

    public int getId() {
        return id;
    }

    public String getReaderId() {
        return readerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Reader{" +
                "id=" + id +
                ", readerId='" + readerId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
