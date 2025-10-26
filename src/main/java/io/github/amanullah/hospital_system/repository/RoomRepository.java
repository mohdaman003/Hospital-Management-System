package io.github.amanullah.hospital_system.repository;
import io.github.amanullah.hospital_system.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
