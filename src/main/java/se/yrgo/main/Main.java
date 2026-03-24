package se.yrgo.main;

import jakarta.persistence.*;
import se.yrgo.domain.Author;
import se.yrgo.domain.Book;
import se.yrgo.domain.Reader;

import java.util.List;

public class Main {
    public static EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseConfig");

    public static void main(String[] args) {
        // Uppgift 1:
        createAndSaveDataToDatabase();

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // Uppgift 2:
        Author authorBosse = em.createQuery("from Author as author where author.name = 'Bosse Bossesson'", Author.class).getSingleResult();
        System.out.println("Uppgift 1: Author " + authorBosse.getName() + "'s books are:");
        for (Book book : authorBosse.getBooksList()) {
            System.out.println(book.getTitle());
        }

        // Uppgift 3:
        TypedQuery<Book> query2 = em.createQuery("from Book where title='Java for Dummies'", Book.class);
        Book javaBook = query2.getSingleResult();

        TypedQuery<Reader> query3 = em.createQuery("select reader from Reader as reader where :book member of reader.books", Reader.class);

        query3.setParameter("book", javaBook);
        List<Reader> javaReaders = query3.getResultList();
        System.out.println("\nUppgift 3: Readers who has read the book " + javaBook.getTitle());
        for (Reader reader : javaReaders) {
            System.out.println(reader.getName());
        }

        // Uppgift 4:
        List<Author> authors = em.createQuery("from Author as author join author.booksList as books join books.readers", Author.class).getResultList();
        System.out.println("\nUppgift 4: Authors whose books has been read at least by one reader:");
        for (Author author : authors) {
            System.out.println(author.getName());
        }

        // Uppgift 5:
        List<Object[]> resultList = em.createQuery("select author.name, count(book) from Author as author join author.booksList as book group by author.name", Object[].class).getResultList();
        System.out.println("\nUppgift 5: Authors and number of their books:");
        for (Object[] result : resultList) {
            System.out.println(result[0] + ": " + result[1]);
        }

        // Uppgift 6:
        List<Book> fictionBooks = em.createNamedQuery("searchByGenre", Book.class)
                .setParameter("genre", "Fiction")
                .getResultList();

        System.out.println("\nUppgift 6: List of books of specific genre:");
        for (Book book : fictionBooks) {
            System.out.println("Title: " + book.getTitle() + ", Genre: " + book.getGenre() + ", Publication year: " + book.getPublicationYear());
        }

        tx.commit();
        em.close();
    }

    /**
     * Uppgift 1
     * This method creates test data for the database and saves the data in the database.
     */
    public static void createAndSaveDataToDatabase() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // 1.1 Skapa tre författare med olika nationaliteter
        // 1.4 Spara all data i databasen
        Author author1 = new Author("acb123", "Bosse Bossesson", "Sweden");
        Author author2 = new Author("def456", "Lisa Schmidt", "Germany");
        Author author3 = new Author("ghi789", "Olof Anderssen", "Norway");

        em.persist(author1);
        em.persist(author2);
        em.persist(author3);

        // 1.2 Skapa minst fem böcker och koppla dem till författarna
        // 1.4 Spara all data i databasen
        Book book1 = new Book("abc123", "What a Lovely Day", "Fiction", "2018");
        Book book2 = new Book("def456", "Java for Dummies", "Non-fiction", "2024");
        Book book3 = new Book("ghi789", "Python for Dummies", "Non-fiction", "2024");
        Book book4 = new Book("jkl012", "My Little Cat", "Fiction", "2020");
        Book book5 = new Book("mno345", "The Big House", "Fiction", "1983");

        em.persist(book1);
        em.persist(book2);
        em.persist(book3);
        em.persist(book4);
        em.persist(book5);

        author1.addBook(book1);
        author1.addBook(book4);
        author2.addBook(book5);
        author3.addBook(book2);
        author3.addBook(book3);

        // 1.3 Skapa tre läsare och låt dem läsa olika böcker
        // 1.4 Spara all data i databasen
        Reader reader1 = new Reader("abc123", "Lars Larsson", "lars.larsson@example.com");
        Reader reader2 = new Reader("def456", "Sven Svensson", "sven.svensson@example.com");
        Reader reader3 = new Reader("ghi789", "Karl Karlsson", "karl.karlsson@example.com");

        em.persist(reader1);
        em.persist(reader2);
        em.persist(reader3);

        reader1.addBooks(book1);
        reader1.addBooks(book5);
        reader2.addBooks(book2);
        reader2.addBooks(book3);
        reader3.addBooks(book1);
        reader3.addBooks(book2);
        reader3.addBooks(book3);
        reader3.addBooks(book4);

        tx.commit();
        em.close();
    }
}
