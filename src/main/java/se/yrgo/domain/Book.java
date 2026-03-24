package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String bookId;
    private String title;
    private String genre;
    private String publicationYear;

    // We have Many-To-Many relation with Reader
    @ManyToMany
    private Set<Reader> readers;

    public Book() {

    }

    public Book(String bookId, String title, String genre, String publicationYear) {
        this.bookId = bookId;
        this.title = title;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.readers = new HashSet<>();
    }

    public void addReaders(Reader reader) {
        this.readers.add(reader);
        reader.getBooks().add(this);
    }

    public Set<Reader> getReaders() {
        return this.readers;
    }

    public int getId() {
        return id;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", bookId='" + bookId + '\'' +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", publicationYear='" + publicationYear + '\'' +
                '}';
    }
}
