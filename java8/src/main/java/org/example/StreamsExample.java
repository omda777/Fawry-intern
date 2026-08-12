package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.*;
import java.util.stream.Stream;

public class StreamsExample {

    public static void main(final String[] args) {

        List<Author> authors = Library.getAuthors();
        
        banner("Authors information");
        // SOLVED With functional interfaces declared
        Consumer<Author> authorPrintConsumer = new Consumer<Author>() {
            @Override
            public void accept(Author author) {
                System.out.println(author);
            }
        };
        authors
            .stream()
            .forEach(authorPrintConsumer);

        // SOLVED With functional interfaces used directly
        authors
            .stream()
            .forEach(System.out::println);

        banner("Active authors");
        // TODO With functional interfaces declared
        Predicate<Author> activeUser = new Predicate<Author>() {
            @Override
            public boolean test(Author author) {
                return author.active ;
            }
        };

        authors
                .stream()
                .filter(activeUser)
                .forEach(authorPrintConsumer);

        banner("Active authors - lambda");
        // TODO With functional interfaces used directly

        authors
            .stream()
            .filter(author -> author.active == true)
            .forEach(System.out::println);

        banner("Active books for all authors");
        // TODO With functional interfaces declared
        Function<Author , Stream<Book>> mapBook = new Function<Author, Stream<Book>>() {
            @Override
            public Stream<Book> apply(Author author) {
                return author.books.stream();
            }
        };

        Predicate<Book> publishedBookFilter = new Predicate<Book>(){
            @Override
            public boolean test(Book book){
                return book.published == true;
            }
        };

        authors
                .stream()
                        .flatMap(mapBook)
                                .filter(publishedBookFilter)
                                        .forEach(System.out::println);
        banner("Active books for all authors - lambda");
        // TODO With functional interfaces used directly

        authors
                .stream()
                .flatMap(auth -> auth.books.stream())
                .filter(book -> book.published == true)
                .forEach(System.out::println);

        banner("Average price for all books in the library");
        // TODO With functional interfaces declared

        ToIntFunction<Book> bookPrice = new ToIntFunction<Book>() {
            @Override
            public int applyAsInt(Book book) {
                return book.price;
            }
        };

        double avg = authors
                        .stream()
                                .flatMap(mapBook)
                                        .mapToInt(bookPrice)
                                                .average()
                                                        .orElse(0);


        System.out.println("AVG : " + avg);

        banner("Average price for all books in the library - lambda");
        // TODO With functional interfaces used directly
        int sum2 = authors
                    .stream()
                    .flatMap(author -> author.books.stream())
                    .map(book -> book.price)
                    .reduce(0 , (r , x) -> r + x);

        long count = authors.stream()
                .flatMap(author -> author.books.stream())
                .count();

        double avg2 = sum2 / (double)count ;
        System.out.println("avg : " + avg2);

        banner("Active authors that have at least one published book");
        // TODO With functional interfaces declared

        Predicate<Author> haveAtLeastOnePublishedBook = new Predicate<Author>() {
            @Override
            public boolean test(Author author) {
                for(Book book : author.books) {
                    if(book.published == true) return true;
                }
                return false;
            }
        };
        authors
                .stream()
                        .filter(activeUser)
                                .filter(haveAtLeastOnePublishedBook)
                                        .forEach(authorPrintConsumer);

        banner("Active authors that have at least one published book - lambda");
        // TODO With functional interfaces used directly

        authors
                .stream()
                .filter(auth -> auth.active == true)
                .filter(auth -> {
                    for(Book book : auth.books) {
                        if(book.published == true)
                            return true;
                    }
                    return false;
                })
                .forEach(System.out::println);

    }

    private static void banner(final String m) {
        System.out.println("#### " + m + " ####");
    }
}


class Library {
    public static List<Author> getAuthors() {
        return Arrays.asList(
            new Author("Author A", true, Arrays.asList(
                new Book("A1", 100, true),
                new Book("A2", 200, true),
                new Book("A3", 220, true))),
            new Author("Author B", true, Arrays.asList(
                new Book("B1", 80, true),
                new Book("B2", 80, false),
                new Book("B3", 190, true),
                new Book("B4", 210, true))),
            new Author("Author C", true, Arrays.asList(
                new Book("C1", 110, true),
                new Book("C2", 120, false),
                new Book("C3", 130, true))),
            new Author("Author D", false, Arrays.asList(
                new Book("D1", 200, true),
                new Book("D2", 300, false))),
            new Author("Author X", true, Collections.emptyList()));
    }
}

class Author {
    String name;
    boolean active;
    List<Book> books;

    Author(String name, boolean active, List<Book> books) {
        this.name = name;
        this.active = active;
        this.books = books;
    }

    @Override
    public String toString() {
        return name + "\t| " + (active ? "Active" : "Inactive");
    }
}

class Book {
    String name;
    int price;
    boolean published;

    Book(String name, int price, boolean published) {
        this.name = name;
        this.price = price;
        this.published = published;
    }

    @Override
    public String toString() {
        return name + "\t| " + "\t| $" + price + "\t| " + (published ? "Published" : "Unpublished");
    }
}
