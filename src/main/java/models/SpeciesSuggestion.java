package models;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "species_suggestions")
public class SpeciesSuggestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "suggestion_id")
    private Long suggestionId;

    @Column(name = "scientific_name", nullable = false)
    private String scientificName;

    @Column(name = "common_name")
    private String commonName;

    @Column(length = 5000)
    private String description;

    @Column(name = "image_path")
    private String imagePath;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private SuggestionStatus status = SuggestionStatus.PENDING;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public enum SuggestionStatus {
        PENDING, APPROVED, REJECTED
    }

    public SpeciesSuggestion() {}

    public SpeciesSuggestion(User user, String scientificName, String commonName, String description) {
        this.user = user;
        this.scientificName = scientificName;
        this.commonName = commonName;
        this.description = description;
    }

    public Long getSuggestionId() { return suggestionId; }
    public void setSuggestionId(Long suggestionId) { this.suggestionId = suggestionId; }

    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }

    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public SuggestionStatus getStatus() { return status; }
    public void setStatus(SuggestionStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}