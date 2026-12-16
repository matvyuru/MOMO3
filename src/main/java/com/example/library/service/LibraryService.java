package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    // Authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Author findAuthor(Integer id) {
        return authorRepository.findById(id).orElse(null);
    }

    public void saveAuthor(Author author) {
        authorRepository.save(author);
    }

    public void deleteAuthor(Integer id) {
        authorRepository.deleteById(id);
    }

    // Books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book findBook(Integer id) {
        return bookRepository.findById(id).orElse(null);
    }

    public void saveBook(Book book) {
        if (book.getIsbn() == null || book.getIsbn().isBlank()) {
            book.setIsbn(generateIsbn());
        }
        bookRepository.save(book);
    }

    public List<Book> getBooksByAuthor(Integer authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }

    private String generateIsbn() {
        StringBuilder sb = new StringBuilder("978");
        for (int i = 0; i < 9; i++) {
            sb.append((int)(Math.random() * 10));
        }
        String digits = sb.toString();
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = digits.charAt(i) - '0';
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        int check = (10 - (sum % 10)) % 10;
        return digits.substring(0, 3) + "-" +
                digits.substring(3, 4) + "-" +
                digits.substring(4, 8) + "-" +
                digits.substring(8, 12) + "-" + check;
    }
}