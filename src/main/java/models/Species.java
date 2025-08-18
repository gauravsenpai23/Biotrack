package models;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "species")
public class Species {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "species_id")
    private Long speciesId;

    @Column(name = "scientific_name", nullable = false)
    private String scientificName;

    @Column(name = "common_name")
    private String commonName;

    @Column(length = 5000)
    private String description;

    @Column(name = "conservation_status")
    @Enumerated(EnumType.STRING)
    private ConservationStatus conservationStatus = ConservationStatus.LEAST_CONCERN;

    @Column(name = "verified")
    private Boolean verified = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by", nullable = false)
    private User addedByUser;

    @OneToMany(mappedBy = "species", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Observation> observations;

    public Species() {}

    public Species(String scientificName, String commonName, String description, User addedByUser) {
        this.scientificName = scientificName;
        this.commonName = commonName;
        this.description = description;
        this.addedByUser = addedByUser;
    }

    public enum ConservationStatus {
        LEAST_CONCERN("Least Concern"),
        NEAR_THREATENED("Near Threatened"),
        VULNERABLE("Vulnerable"),
        ENDANGERED("Endangered"),
        CRITICALLY_ENDANGERED("Critically Endangered");

        private final String displayName;

        ConservationStatus(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    public Long getSpeciesId() { return speciesId; }
    public void setSpeciesId(Long speciesId) { this.speciesId = speciesId; }

    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }

    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ConservationStatus getConservationStatus() { return conservationStatus; }
    public void setConservationStatus(ConservationStatus conservationStatus) { this.conservationStatus = conservationStatus; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public User getAddedByUser() { return addedByUser; }
    public void setAddedByUser(User addedByUser) { this.addedByUser = addedByUser; }

    public List<Observation> getObservations() { return observations; }
    public void setObservations(List<Observation> observations) { this.observations = observations; }
}