
package com.Library.LibraryManagement.service;

import com.Library.LibraryManagement.entity.Book;
import com.Library.LibraryManagement.entity.IssueRecord;
import com.Library.LibraryManagement.entity.User;
import com.Library.LibraryManagement.repository.BookRepository;
import com.Library.LibraryManagement.repository.IssueRecordRepository;
import com.Library.LibraryManagement.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueRecordService {

    private final IssueRecordRepository issueRecordRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public IssueRecordService(
            IssueRecordRepository issueRecordRepository,
            UserRepository userRepository,
            BookRepository bookRepository) {

        this.issueRecordRepository = issueRecordRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    // Get all issue records
    public List<IssueRecord> getAllIssueRecords() {
        return issueRecordRepository.findAll();
    }

    // Get issue record by ID
    public IssueRecord getIssueRecordById(Long id) {
        return issueRecordRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Issue record not found"));
    }

    // Issue a book to the logged-in user
    @Transactional
    public IssueRecord issueBook(Long bookId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.getIsAvailable()) {
            throw new RuntimeException("Book is not available");
        }
        IssueRecord issueRecord = new IssueRecord();
        issueRecord.setUser(user);
        issueRecord.setBook(book);
        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(14));
        issueRecord.setIsReturned(false);
        book.setIsAvailable(false);
        bookRepository.save(book);
        return issueRecordRepository.save(issueRecord);
    }

    // Return a book
    @Transactional
    public IssueRecord returnBook(Long issueId) {
        IssueRecord issueRecord = issueRecordRepository.findById(issueId).orElseThrow(() ->
                new RuntimeException("Issue record not found"));
        if (Boolean.TRUE.equals(issueRecord.getIsReturned())) {
            throw new RuntimeException("Book is already returned");
        }
        issueRecord.setReturnDate(LocalDate.now());
        issueRecord.setIsReturned(true);

        Book book = issueRecord.getBook();
        book.setIsAvailable(true);

        bookRepository.save(book);
        return issueRecordRepository.save(issueRecord);
    }

    // Delete issue record
    @Transactional
    public void deleteIssueRecord(Long id) {

        IssueRecord issueRecord = issueRecordRepository.findById(id).orElseThrow(() ->
                        new RuntimeException("Issue record not found"));

        if (!Boolean.TRUE.equals(issueRecord.getIsReturned())) {
            Book book = issueRecord.getBook();
            book.setIsAvailable(true);
            bookRepository.save(book);
        }

        issueRecordRepository.delete(issueRecord);
    }
}
