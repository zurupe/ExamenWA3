/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.books.services;

/**
 *
 * @author zurupe
 */
import java.util.List;
import java.util.Optional;

import com.example.books.dto.GenreCountDTO;
import com.example.books.models.entities.Book;

public interface IBookService {
     // CRUD básico
    List<Book> getAllBooks();
    Optional<Book> getBookById(Long id);
    Book createBook(Book book);
    Book updateBook(Long id, Book book);
    void deleteBook(Long id);

    // Reportes y consultas avanzadas
    List<GenreCountDTO> getBooksCountByGenre();
              // género, cantidad
    List<Object[]> getBooksAverageAndRangeByGenre();    // género, avg, min, max
    List<Book> getBooksWithLowStock();                  // libros con stock bajo
    List<Object[]> getPublishersWithMostTitles();       // editorial, cantidad
    List<Object[]> getAuthorsWithMostTitles();          // autor, cantidad

}
