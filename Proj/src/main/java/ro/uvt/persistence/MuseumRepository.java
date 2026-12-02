package ro.uvt.persistence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.models.Museum;

@Repository
public interface MuseumRepository extends JpaRepository<Museum, Long>{
}
