package tn.iit.eventbooking.event.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "events")
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private int availableSeats;

    protected Event() {}
    public Event(String title, int availableSeats) {
        this.title = title;
        this.availableSeats = availableSeats;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public int getAvailableSeats() { return availableSeats; }
}
