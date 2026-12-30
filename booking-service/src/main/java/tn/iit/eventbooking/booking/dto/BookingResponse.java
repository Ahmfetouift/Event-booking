package tn.iit.eventbooking.booking.dto;
import tn.iit.eventbooking.booking.entity.Booking;

public record BookingResponse(Long id, Long userId, Long eventId, int seats) {
    public static BookingResponse from(Booking b) {
        return new BookingResponse(b.getId(), b.getUserId(), b.getEventId(), b.getSeats());
    }
}
