package ro.uvt.persistence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.models.Exhibition;

@Repository
public interface ExhibitionRepository extends JpaRepository<Exhibition, Long>{
}
