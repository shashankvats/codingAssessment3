package service;

import entity.Book;

import java.util.*;

public class LibraryAnalytics {

    private Map<String, Book> books = new HashMap<>();

    public void loadBooks(List<String> records) {

        // COMPLETE
    }

    public List<Book> topRatedBooks(int n) {

        // COMPLETE
        return null;
    }

    public Map<String, Double> averageRatingByCategory() {

        // COMPLETE
        return null;
    }

    public Optional<Book> mostBorrowedBook() {

        // COMPLETE
        return Optional.empty();
    }

    public Set<String> authorsWithMultipleCategories() {

        // COMPLETE
        return null;
    }

    public Map<String,List<Book>> groupBooksByAuthor() {

        // COMPLETE
        return null;
    }

    public List<String> suspiciousBooks() {

        // COMPLETE
        return null;
    }

    public Map<String, Map<String, Book>> categoryWiseTopRatedBookByEachAuthor() {
        return Map.of();
    }
}

