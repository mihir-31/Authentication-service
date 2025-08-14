package com.space.journalApp.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@ApiModel(description = "Journal entry entity model")
@Entity
@Table(name = "journal_entries")
public class JournalEntry {
    
    @ApiModelProperty(value = "Unique identifier for the journal entry", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ApiModelProperty(value = "Title of the journal entry", required = true, example = "My First Entry")
    @NotBlank
    @Size(max = 200)
    private String title;

    @ApiModelProperty(value = "Content/body of the journal entry", required = true, example = "Today was an amazing day...")
    @NotBlank
    @Size(max = 5000)
    @Column(columnDefinition = "TEXT")
    private String content;

    @ApiModelProperty(value = "User who owns this journal entry")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ApiModelProperty(value = "Timestamp when the entry was created")
    private LocalDateTime createdAt;

    @ApiModelProperty(value = "Timestamp when the entry was last updated")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public JournalEntry() {}

    public JournalEntry(String title, String content, User user) {
        this.title = title;
        this.content = content;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
