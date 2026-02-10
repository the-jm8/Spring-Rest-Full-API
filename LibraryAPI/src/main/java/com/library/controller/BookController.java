package com.library.controller;

import com.library.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * BookController - REST API endpoints for book management
 * Handles all HTTP requests related to books
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    // In-memory storage for books (instead of database)
    // In a real application, this would be replaced with a database and repository
    private List<Book> books = new ArrayList<>();
    private Long nextId = 4L;

    /**
     * Constructor - Initialize with sample books
     */
    public BookController() {
        // Create 3 sample books as per requirement
        books.add(new Book(1L, "Clean Code", "Robert Martin", "978-0132350884", 2008));
        books.add(new Book(2L, "Effective Java", "Joshua Bloch", "978-0134685991", 2018));
        books.add(new Book(3L, "Design Patterns", "Gang of Four", "978-0201633610", 1994));
    }

    /**
     * GET /api/books
     * Retrieves all books from the library
     * 
     * @return ResponseEntity with list of all books and HTTP 200 (OK)
     * 
     * Example Response:
     * [
     *   {
     *     "id": 1,
     *     "title": "Clean Code",
     *     "author": "Robert Martin",
     *     "isbn": "978-0132350884",
     *     "publicationYear": 2008
     *   }
     * ]
     */
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        // Returns 200 OK with list of books
        return ResponseEntity.ok(books);
    }

    /**
     * GET /api/books/{id}
     * Retrieves a specific book by its ID
     * 
     * @param id the book ID to search for
     * @return ResponseEntity with book if found (200 OK), or 404 NOT FOUND if not found
     * 
     * Example Success Response (200):
     * {
     *   "id": 1,
     *   "title": "Clean Code",
     *   "author": "Robert Martin",
     *   "isbn": "978-0132350884",
     *   "publicationYear": 2008
     * }
     * 
     * Example Error Response (404):
     * {
     *   "message": "Book not found with id: 999"
     * }
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        // Search for book with given ID
        Optional<Book> book = books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();

        // Return 200 OK if found, 404 NOT FOUND if not found
        if (book.isPresent()) {
            return ResponseEntity.ok(book.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book not found with id: " + id);
        }
    }

    /**
     * GET /api/books/search?title={title}
     * Searches for books by title (case-insensitive partial match)
     * 
     * @param title the book title to search for
     * @return ResponseEntity with list of matching books and HTTP 200 (OK)
     * 
     * Example Request: GET /api/books/search?title=clean
     * Example Response (200):
     * [
     *   {
     *     "id": 1,
     *     "title": "Clean Code",
     *     "author": "Robert Martin",
     *     "isbn": "978-0132350884",
     *     "publicationYear": 2008
     *   }
     * ]
     */
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        // Filter books by title (case-insensitive search)
        List<Book> result = books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();

        // Return 200 OK with matching books (empty list if no matches)
        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/books
     * Adds a new book to the library
     * 
     * @param book the book object sent in request body
     * @return ResponseEntity with created book and HTTP 201 (CREATED)
     * 
     * Example Request:
     * {
     *   "title": "Spring in Action",
     *   "author": "Craig Walls",
     *   "isbn": "978-1617299919",
     *   "publicationYear": 2022
     * }
     * 
     * Example Response (201):
     * {
     *   "id": 4,
     *   "title": "Spring in Action",
     *   "author": "Craig Walls",
     *   "isbn": "978-1617299919",
     *   "publicationYear": 2022
     * }
     */
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        // Assign auto-incremented ID
        book.setId(nextId++);
        
        // Add book to collection
        books.add(book);
        
        // Return 201 CREATED with the newly created book
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    /**
     * DELETE /api/books/{id}
     * Deletes a book from the library by ID
     * 
     * @param id the book ID to delete
     * @return ResponseEntity with 204 (NO CONTENT) if successful, 404 NOT FOUND if not found
     * 
     * Example Success Response (204):
     * (No content in response body)
     * 
     * Example Error Response (404):
     * {
     *   "message": "Book not found with id: 999"
     * }
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        // Find and remove book by ID
        Optional<Book> book = books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();

        if (book.isPresent()) {
            // Remove the book from collection
            books.remove(book.get());
            // Return 204 NO CONTENT (successful deletion)
            return ResponseEntity.noContent().build();
        } else {
            // Return 404 NOT FOUND if book doesn't exist
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book not found with id: " + id);
        }
    }
}
