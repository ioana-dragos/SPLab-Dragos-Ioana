package ro.uvt.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.models.ContentBlock;

@Repository
public interface ContentBlockRepository extends JpaRepository<ContentBlock, Long> {
}