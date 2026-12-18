package com.Library.LibraryManagement.controller;

import com.Library.LibraryManagement.entity.IssueRecord;
import com.Library.LibraryManagement.service.IssueRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueRecordController {

    private final IssueRecordService issueRecordService;

    public IssueRecordController(IssueRecordService issueRecordService) {
        this.issueRecordService = issueRecordService;
    }

    // Get all issue records
    @GetMapping
    public ResponseEntity<List<IssueRecord>> getAllIssueRecords() {
        return ResponseEntity.ok(issueRecordService.getAllIssueRecords());
    }

    // Get issue record by ID
    @GetMapping("/{id}")
    public ResponseEntity<IssueRecord> getIssueRecordById(@PathVariable Long id) {
        return ResponseEntity.ok(issueRecordService.getIssueRecordById(id));
    }

    // Issue a book
    @PostMapping("/issue")
    public ResponseEntity<IssueRecord> issueBook(
            @RequestParam Long userId,
            @RequestParam Long bookId) {

        return ResponseEntity.ok(
                issueRecordService.issueBook(bookId)
        );
    }

    // Return a book
    @PutMapping("/return/{issueId}")
    public ResponseEntity<IssueRecord> returnBook(@PathVariable Long issueId) {
        return ResponseEntity.ok(
                issueRecordService.returnBook(issueId)
        );
    }

    // Delete issue record
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIssueRecord(@PathVariable Long id) {
        issueRecordService.deleteIssueRecord(id);
        return ResponseEntity.ok("Issue record deleted successfully");
    }
}