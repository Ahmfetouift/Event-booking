package tn.iit.eventbooking.user.dto;
import jakarta.validation.constraints.*;

public record UserRequest(@NotBlank String name, @NotBlank @Email String email) {}
