package com.space.journalApp.controller;

import com.space.journalApp.entity.JournalEntry;
import com.space.journalApp.entity.User;
import com.space.journalApp.repository.JournalEntryRepository;
import com.space.journalApp.repository.UserRepository;
import com.space.journalApp.security.services.UserDetailsImpl;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@Api(tags = "Journal Management", description = "Journal entry management endpoints with role-based access control")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserRepository userRepository;

    @ApiOperation(value = "Get User's Journal Entries", notes = "Retrieve all journal entries for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entries retrieved successfully", response = JournalEntry.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied")
    })
    @ApiImplicitParam(name = "Authorization", value = "JWT token", required = true, dataType = "string", paramType = "header", example = "Bearer <JWT_TOKEN>")
    @GetMapping("/entries")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<JournalEntry>> getAllEntries() {
        User currentUser = getCurrentUser();
        List<JournalEntry> entries = journalEntryRepository.findByUserOrderByCreatedAtDesc(currentUser);
        return ResponseEntity.ok(entries);
    }

    @ApiOperation(value = "Get Paginated Journal Entries", notes = "Retrieve paginated journal entries for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entries retrieved successfully", response = Page.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied")
    })
    @GetMapping("/entries/page")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<JournalEntry>> getPaginatedEntries(
            @ApiParam(value = "Page number (0-based)", example = "0") @RequestParam(defaultValue = "0") int page,
            @ApiParam(value = "Page size", example = "10") @RequestParam(defaultValue = "10") int size) {
        User currentUser = getCurrentUser();
        Pageable pageable = PageRequest.of(page, size);
        Page<JournalEntry> entries = journalEntryRepository.findByUserOrderByCreatedAtDesc(currentUser, pageable);
        return ResponseEntity.ok(entries);
    }

    @ApiOperation(value = "Get Journal Entry by ID", notes = "Retrieve a specific journal entry (only if owned by current user)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entry retrieved successfully", response = JournalEntry.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied"),
            @ApiResponse(code = 404, message = "Entry not found")
    })
    @GetMapping("/entries/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<JournalEntry> getEntryById(
            @ApiParam(value = "Entry ID", required = true, example = "1") @PathVariable Long id) {
        User currentUser = getCurrentUser();
        Optional<JournalEntry> entry = journalEntryRepository.findById(id);
        
        if (entry.isPresent() && entry.get().getUser().getId().equals(currentUser.getId())) {
            return ResponseEntity.ok(entry.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @ApiOperation(value = "Create Journal Entry", notes = "Create a new journal entry for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entry created successfully", response = JournalEntry.class),
            @ApiResponse(code = 400, message = "Invalid input data"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied")
    })
    @PostMapping("/entries")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<JournalEntry> createEntry(
            @ApiParam(value = "Journal entry details", required = true) @Valid @RequestBody JournalEntry journalEntry) {
        User currentUser = getCurrentUser();
        journalEntry.setUser(currentUser);
        JournalEntry savedEntry = journalEntryRepository.save(journalEntry);
        return ResponseEntity.ok(savedEntry);
    }

    @ApiOperation(value = "Update Journal Entry", notes = "Update an existing journal entry (only if owned by current user)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entry updated successfully", response = JournalEntry.class),
            @ApiResponse(code = 400, message = "Invalid input data"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied"),
            @ApiResponse(code = 404, message = "Entry not found")
    })
    @PutMapping("/entries/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<JournalEntry> updateEntry(
            @ApiParam(value = "Entry ID", required = true, example = "1") @PathVariable Long id, 
            @ApiParam(value = "Updated entry details", required = true) @Valid @RequestBody JournalEntry journalEntryDetails) {
        User currentUser = getCurrentUser();
        Optional<JournalEntry> entry = journalEntryRepository.findById(id);
        
        if (entry.isPresent() && entry.get().getUser().getId().equals(currentUser.getId())) {
            JournalEntry existingEntry = entry.get();
            existingEntry.setTitle(journalEntryDetails.getTitle());
            existingEntry.setContent(journalEntryDetails.getContent());
            JournalEntry updatedEntry = journalEntryRepository.save(existingEntry);
            return ResponseEntity.ok(updatedEntry);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @ApiOperation(value = "Delete Journal Entry", notes = "Delete a journal entry (only if owned by current user)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entry deleted successfully"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied"),
            @ApiResponse(code = 404, message = "Entry not found")
    })
    @DeleteMapping("/entries/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteEntry(
            @ApiParam(value = "Entry ID", required = true, example = "1") @PathVariable Long id) {
        User currentUser = getCurrentUser();
        Optional<JournalEntry> entry = journalEntryRepository.findById(id);
        
        if (entry.isPresent() && entry.get().getUser().getId().equals(currentUser.getId())) {
            journalEntryRepository.delete(entry.get());
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @ApiOperation(value = "Search Entries by Title", notes = "Search journal entries by title for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Search completed successfully", response = JournalEntry.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied")
    })
    @GetMapping("/entries/search/title")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<JournalEntry>> searchByTitle(
            @ApiParam(value = "Title search term", required = true, example = "My Journal") @RequestParam String title) {
        User currentUser = getCurrentUser();
        List<JournalEntry> entries = journalEntryRepository.findByUserAndTitleContainingIgnoreCaseOrderByCreatedAtDesc(currentUser, title);
        return ResponseEntity.ok(entries);
    }

    @ApiOperation(value = "Search Entries by Content", notes = "Search journal entries by content for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Search completed successfully", response = JournalEntry.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied")
    })
    @GetMapping("/entries/search/content")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<JournalEntry>> searchByContent(
            @ApiParam(value = "Content search term", required = true, example = "Today I learned") @RequestParam String content) {
        User currentUser = getCurrentUser();
        List<JournalEntry> entries = journalEntryRepository.findByUserAndContentContainingIgnoreCaseOrderByCreatedAtDesc(currentUser, content);
        return ResponseEntity.ok(entries);
    }

    @ApiOperation(value = "Get All Entries (Admin Only)", notes = "Retrieve all journal entries from all users (Admin role required)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entries retrieved successfully", response = JournalEntry.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied - Admin role required")
    })
    @GetMapping("/admin/all-entries")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<JournalEntry>> getAllEntriesForAdmin() {
        List<JournalEntry> allEntries = journalEntryRepository.findAll();
        return ResponseEntity.ok(allEntries);
    }

    @ApiOperation(value = "Delete Any Entry (Admin Only)", notes = "Delete any journal entry (Admin role required)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Entry deleted successfully"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied - Admin role required"),
            @ApiResponse(code = 404, message = "Entry not found")
    })
    @DeleteMapping("/admin/entries/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteAnyEntry(
            @ApiParam(value = "Entry ID", required = true, example = "1") @PathVariable Long id) {
        Optional<JournalEntry> entry = journalEntryRepository.findById(id);
        if (entry.isPresent()) {
            journalEntryRepository.delete(entry.get());
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Helper method to get current authenticated user
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
