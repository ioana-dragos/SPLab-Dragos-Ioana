package ro.uvt.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.models.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
