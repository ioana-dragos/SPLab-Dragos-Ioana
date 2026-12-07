package ro.uvt.models;

import jakarta.persistence.*;
import ro.uvt.services.Visitor;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="content_blocks")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "block_type", discriminatorType = DiscriminatorType.STRING)
public abstract class ContentBlock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="artwork_id")
    @JsonIgnore
    private Artwork artwork;

    public ContentBlock() {}

    public ContentBlock(Long id) {
            this.id=id;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Artwork getArtwork() {
        return artwork;
    }

    public void setArtwork(Artwork artwork) {
        this.artwork = artwork;
    }

    public abstract void accept(Visitor visitor);
}
