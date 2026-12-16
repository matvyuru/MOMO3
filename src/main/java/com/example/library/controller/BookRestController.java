package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookRestController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping
    public List<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Integer id) {
        Book book = libraryService.findBook(id);
        return book != null ? ResponseEntity.ok(book) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        libraryService.saveBook(book);
        return book;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer id, @RequestBody Book book) {
        Book existing = libraryService.findBook(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setTitle(book.getTitle());
        existing.setPublishYear(book.getPublishYear());
        existing.setIsbn(book.getIsbn());
        if (book.getAuthor() != null && book.getAuthor().getId() != null) {
            Author author = libraryService.findAuthor(book.getAuthor().getId());
            existing.setAuthor(author);
        }
        libraryService.saveBook(existing);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer id) {
        libraryService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    // XML с XSL-инструкцией (список всех книг)
    @GetMapping(value = "/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getBooksXml() {
        List<Book> books = libraryService.getAllBooks();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(buildBooksXml(books));
    }

    // XML с XSL-инструкцией (одна книга)
    @GetMapping(value = "/{id}/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getBookXml(@PathVariable Integer id) {
        Book b = libraryService.findBook(id);
        if (b == null) return ResponseEntity.notFound().build();
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/book.xsl\"?>\n");
        sb.append("<book>\n");
        sb.append("  <id>").append(b.getId()).append("</id>\n");
        sb.append("  <title>").append(b.getTitle()).append("</title>\n");
        sb.append("  <publishYear>").append(b.getPublishYear()).append("</publishYear>\n");
        sb.append("  <isbn>").append(b.getIsbn()).append("</isbn>\n");
        if (b.getAuthor() != null) {
            sb.append("  <authorId>").append(b.getAuthor().getId()).append("</authorId>\n");
            sb.append("  <authorName>")
                    .append(b.getAuthor().getFirstName()).append(" ")
                    .append(b.getAuthor().getLastName())
                    .append("</authorName>\n");
        }
        sb.append("</book>");
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(sb.toString());
    }

    // XML с XSL-инструкцией (книги конкретного автора)
    @GetMapping(value = "/author/{authorId}/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getBooksByAuthorXml(@PathVariable Integer authorId) {
        List<Book> books = libraryService.getBooksByAuthor(authorId);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(buildBooksXml(books));
    }

    // Вспомогательный метод для сборки XML списка книг
    private String buildBooksXml(List<Book> books) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/books.xsl\"?>\n");
        sb.append("<books>\n");
        for (Book b : books) {
            sb.append("  <book>\n");
            sb.append("    <id>").append(b.getId()).append("</id>\n");
            sb.append("    <title>").append(b.getTitle()).append("</title>\n");
            sb.append("    <publishYear>").append(b.getPublishYear()).append("</publishYear>\n");
            sb.append("    <isbn>").append(b.getIsbn()).append("</isbn>\n");
            if (b.getAuthor() != null) {
                sb.append("    <authorId>").append(b.getAuthor().getId()).append("</authorId>\n");
                sb.append("    <authorName>")
                        .append(b.getAuthor().getFirstName()).append(" ")
                        .append(b.getAuthor().getLastName())
                        .append("</authorName>\n");
            }
            sb.append("  </book>\n");
        }
        sb.append("</books>");
        return sb.toString();
    }
}