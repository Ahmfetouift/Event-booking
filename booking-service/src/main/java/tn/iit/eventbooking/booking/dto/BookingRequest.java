package tn.iit.eventbooking.booking.dto;
import jakarta.validation.constraints.*;

public record BookingRequest(@NotNull Long userId, @NotNull Long eventId, @NotNull @Min(1) Integer seats) {}
