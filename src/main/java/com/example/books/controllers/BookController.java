package com.example.books.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.books.dto.GenreCountDTO;
import com.example.books.models.entities.Book;
import com.example.books.services.IBookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/libros")
public class BookController {
    
    private final IBookService bookService;

    public BookController(IBookService bookService) {
        this.bookService = bookService;
    }

    // 📚 CRUD BÁSICO
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createBook(@Valid @RequestBody Book book) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookService.createBook(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Book book) {
        try {
            return ResponseEntity.ok(bookService.updateBook(id, book));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    // 📊 REPORTES Y CONSULTAS
    @GetMapping("/genero-conteo")
    public List<GenreCountDTO> getBooksCountByGenre() {
        return bookService.getBooksCountByGenre();
    }


    @GetMapping("/prom-y-rango-genero")
    public ResponseEntity<List<Object[]>> getBooksAverageAndRangeByGenre() {
        return ResponseEntity.ok(bookService.getBooksAverageAndRangeByGenre());
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Book>> getBooksWithLowStock() {
        return ResponseEntity.ok(bookService.getBooksWithLowStock());
    }

    @GetMapping("/editoriales-mas-titulos")
    public ResponseEntity<List<Object[]>> getPublishersWithMostTitles() {
        return ResponseEntity.ok(bookService.getPublishersWithMostTitles());
    }

    @GetMapping("/autores-mas-titulos")
    public ResponseEntity<List<Object[]>> getAuthorsWithMostTitles() {
        return ResponseEntity.ok(bookService.getAuthorsWithMostTitles());
    }
}


