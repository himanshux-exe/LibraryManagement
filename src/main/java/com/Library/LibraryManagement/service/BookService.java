package com.Library.LibraryManagement.service;

import com.Library.LibraryManagement.dto.BookDto;
import com.Library.LibraryManagement.entity.Book;
import com.Library.LibraryManagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id){
        return bookRepository.findById(id);
    }

    public Book addBook(BookDto bookDto){
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setIbn(bookDto.getIbn());
        book.setAuthor(bookDto.getAuthor());
        book.setIsAvailable(bookDto.getIsAvailable());

        return bookRepository.save(book);
    }

    public Book updateBook(Long id, BookDto bookDto) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent()) {
            Book existingBook = book.get();
            existingBook.setTitle(bookDto.getTitle());
            existingBook.setAuthor(bookDto.getAuthor());
            existingBook.setIbn(bookDto.getIbn());
            return bookRepository.save(existingBook);
        }
        throw new RuntimeException("Book not found with id: " + id);
    }

    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        bookRepository.delete(book);
    }
}
