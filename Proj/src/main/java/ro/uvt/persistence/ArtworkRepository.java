package ro.uvt.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.models.Artwork;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long>{
}
