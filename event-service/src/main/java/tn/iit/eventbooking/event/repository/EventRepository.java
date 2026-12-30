package tn.iit.eventbooking.event.repository;
import tn.iit.eventbooking.event.entity.Event;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface EventRepository extends JpaRepository<Event, Long> {
    @Modifying
    @Query("update Event e set e.availableSeats = e.availableSeats - :n where e.id = :id and e.availableSeats >= :n")
    int reserve(@Param("id") Long id, @Param("n") int n);
}
