package tn.iit.eventbooking.booking.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long eventId;
    private int seats;

    protected Booking() {}
    public Booking(Long userId, Long eventId, int seats) {
        this.userId = userId;
        this.eventId = eventId;
        this.seats = seats;
    }
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getEventId() { return eventId; }
    public int getSeats() { return seats; }
}
