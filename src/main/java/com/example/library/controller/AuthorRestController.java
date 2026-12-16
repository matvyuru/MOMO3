package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorRestController {

    @Autowired
    private LibraryService libraryService;

    // JSON / XML по Accept
    @GetMapping
    public List<Author> getAllAuthors() {
        return libraryService.getAllAuthors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthor(@PathVariable Integer id) {
        Author author = libraryService.findAuthor(id);
        return author != null ? ResponseEntity.ok(author) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
        libraryService.saveAuthor(author);
        return author;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor(@PathVariable Integer id, @RequestBody Author author) {
        Author existing = libraryService.findAuthor(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setFirstName(author.getFirstName());
        existing.setLastName(author.getLastName());
        existing.setCountry(author.getCountry());
        libraryService.saveAuthor(existing);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Integer id) {
        libraryService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }

    // XML с XSL-инструкцией (для браузера)
    @GetMapping(value = "/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getAuthorsXml() {
        List<Author> authors = libraryService.getAllAuthors();
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/authors.xsl\"?>\n");
        sb.append("<authors>\n");
        for (Author a : authors) {
            sb.append("  <author>\n");
            sb.append("    <id>").append(a.getId()).append("</id>\n");
            sb.append("    <firstName>").append(a.getFirstName()).append("</firstName>\n");
            sb.append("    <lastName>").append(a.getLastName()).append("</lastName>\n");
            sb.append("    <country>").append(a.getCountry()).append("</country>\n");
            sb.append("  </author>\n");
        }
        sb.append("</authors>");
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(sb.toString());
    }

    @GetMapping(value = "/{id}/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getAuthorXml(@PathVariable Integer id) {
        Author a = libraryService.findAuthor(id);
        if (a == null) return ResponseEntity.notFound().build();
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/author.xsl\"?>\n");
        sb.append("<author>\n");
        sb.append("  <id>").append(a.getId()).append("</id>\n");
        sb.append("  <firstName>").append(a.getFirstName()).append("</firstName>\n");
        sb.append("  <lastName>").append(a.getLastName()).append("</lastName>\n");
        sb.append("  <country>").append(a.getCountry()).append("</country>\n");
        sb.append("</author>");
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(sb.toString());
    }
}