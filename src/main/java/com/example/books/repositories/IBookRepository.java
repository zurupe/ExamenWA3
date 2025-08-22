package com.example.books.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.books.models.entities.Book;

@Repository
public interface IBookRepository extends JpaRepository<Book, Long> {

    // Contar libros por género
    @Query("SELECT b.genero, COUNT(b) FROM Book b GROUP BY b.genero")
    List<Object[]> countBooksByGenre();

    @Query("SELECT b.genero, COUNT(b), MIN(b.anio_publicacion), MAX(b.anio_publicacion) FROM Book b GROUP BY b.genero")
    List<Object[]> averageAndRangeByGenre();


    // Libros con stock bajo (ejemplo: < 5)
    @Query("SELECT b FROM Book b WHERE b.stock < 5")
    List<Book> findBooksWithLowStock();

    // Editoriales con más títulos
    @Query("SELECT b.editorial, COUNT(b) FROM Book b GROUP BY b.editorial ORDER BY COUNT(b) DESC")
    List<Object[]> publishersWithMostTitles();

    // Autores con más títulos
    @Query("SELECT b.autor, COUNT(b) FROM Book b GROUP BY b.autor ORDER BY COUNT(b) DESC")
    List<Object[]> authorsWithMostTitles();
}

