package tn.iit.eventbooking.event.dto;
import jakarta.validation.constraints.*;

public record EventRequest(@NotBlank String title, @NotNull @Min(0) Integer availableSeats) {}
