package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String authorId;
    private String name;
    private String nationality;

    // We have One-To-Many relation with Book
    @OneToMany
    // No new table (author_book), instead foreign key in book table
    @JoinColumn(name = "AUTHOR_FK")
    private Set<Book> booksList;

    public Author() {
    }

    public Author(String authorId, String name, String nationality) {
        this.authorId = authorId;
        this.name = name;
        this.nationality = nationality;
        this.booksList = new HashSet<>();
    }

    // In order to add books to author:
    public void addBook(Book book) {
        this.booksList.add(book);
    }

    // Can't modify set from outside
    public Set<Book> getBooksList() {
        Set<Book> unmodifiableList = Collections.unmodifiableSet(this.booksList);
        return unmodifiableList;
    }

    public int getId() {
        return id;
    }

    public String getAuthorId() {
        return authorId;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", authorId='" + authorId + '\'' +
                ", name='" + name + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}
