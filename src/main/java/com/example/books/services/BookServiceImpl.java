package com.example.books.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.books.dto.GenreCountDTO;
import com.example.books.models.entities.Book;
import com.example.books.repositories.IBookRepository;

@Service
@Transactional
public class BookServiceImpl implements IBookService {
    
    private final IBookRepository bookRepository;

    public BookServiceImpl(IBookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    @Override
    public List<Book> getAllBooks() {
       return bookRepository.findAll();
    }

    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        if (!bookRepository.existsById(id)) {
            throw new IllegalArgumentException("Book with id " + id + " does not exist.");
        }
        book.setId(id);
        return bookRepository.save(book);    
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new IllegalArgumentException("Book with id " + id + " does not exist.");
        }
        bookRepository.deleteById(id);
    }

    @Override
    public List<GenreCountDTO> getBooksCountByGenre() {
        List<Object[]> results = bookRepository.countBooksByGenre();
        return results.stream()
                .map(obj -> new GenreCountDTO((String) obj[0], (Long) obj[1]))
                .toList();
    }


    @Override
    public List<Object[]> getBooksAverageAndRangeByGenre() {
        return bookRepository.averageAndRangeByGenre();
    }

    @Override
    public List<Book> getBooksWithLowStock() {
        return bookRepository.findBooksWithLowStock();
    }

    @Override
    public List<Object[]> getPublishersWithMostTitles() {
        return bookRepository.publishersWithMostTitles();
    }

    @Override
    public List<Object[]> getAuthorsWithMostTitles() {
        return bookRepository.authorsWithMostTitles();
    }
}

