package io.github.amanullah.hospitalsystem.repository;
import io.github.amanullah.hospitalsystem.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
