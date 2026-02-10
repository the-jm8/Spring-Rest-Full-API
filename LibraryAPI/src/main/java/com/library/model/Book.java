package com.library.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Book Entity/Model Class
 * This class represents a book in the library system with all required attributes.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    
    /**
     * Unique identifier for the book
     */
    private Long id;
    
    /**
     * Title of the book
     */
    private String title;
    
    /**
     * Author of the book
     */
    private String author;
    
    /**
     * ISBN (International Standard Book Number) - unique book identifier
     */
    private String isbn;
    
    /**
     * Year the book was published
     */
    private int publicationYear;
}
