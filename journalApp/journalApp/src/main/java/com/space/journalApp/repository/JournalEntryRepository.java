package com.space.journalApp.repository;

import com.space.journalApp.entity.JournalEntry;
import com.space.journalApp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JournalEntryRepository extends JpaRepository<JournalEntry, Long> {
    List<JournalEntry> findByUserOrderByCreatedAtDesc(User user);
    
    Page<JournalEntry> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);
    
    List<JournalEntry> findByUserAndTitleContainingIgnoreCaseOrderByCreatedAtDesc(User user, String title);
    
    List<JournalEntry> findByUserAndContentContainingIgnoreCaseOrderByCreatedAtDesc(User user, String content);
}

