package tn.iit.eventbooking.user.controller;
import tn.iit.eventbooking.user.dto.*;
import tn.iit.eventbooking.user.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @GetMapping public List<UserResponse> all() { return service.findAll(); }
    @GetMapping("/{id}") public UserResponse one(@PathVariable("id") Long id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody UserRequest r) { return service.create(r); }
}
