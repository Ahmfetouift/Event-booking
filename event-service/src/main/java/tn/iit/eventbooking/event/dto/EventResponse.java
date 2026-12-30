package tn.iit.eventbooking.event.dto;
import tn.iit.eventbooking.event.entity.Event;

public record EventResponse(Long id, String title, int availableSeats) {
    public static EventResponse from(Event x) {
        return new EventResponse(x.getId(), x.getTitle(), x.getAvailableSeats());
    }
}
