package tn.iit.eventbooking.booking.repository;
import tn.iit.eventbooking.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {}
