package com.example.bookservice.controller;

import com.example.bookservice.exception.BookNotFoundException;
import com.example.bookservice.model.Book;
import com.example.bookservice.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // GET: Получить все книги
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // GET: Получить книгу по ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
    	Book book = bookRepository.findById(id)
            .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
    	return ResponseEntity.ok(book);
    }

    // POST: Создать новую книгу
    @PostMapping
    public ResponseEntity<?> createBook(@Valid @RequestBody Book book) {
        // @Valid проверяет ограничения из модели (например, @NotBlank)
        Book savedBook = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    // DELETE: Удалить книгу по ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (!bookRepository.existsById(id)) {
            // Если книги нет, возвращаем 404
            return ResponseEntity.notFound().build();
        }
        bookRepository.deleteById(id);
        // При успешном удалении возвращаем 204 No Content
        return ResponseEntity.noContent().build();
    }
}
