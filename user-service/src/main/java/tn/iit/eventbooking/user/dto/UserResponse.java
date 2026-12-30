package tn.iit.eventbooking.user.dto;
import tn.iit.eventbooking.user.entity.User;

public record UserResponse(Long id, String name, String email) {
    public static UserResponse from(User x) {
        return new UserResponse(x.getId(), x.getName(), x.getEmail());
    }
}
