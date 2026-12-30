package tn.iit.eventbooking.event.controller;
import tn.iit.eventbooking.event.dto.*;
import tn.iit.eventbooking.event.service.EventService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService service;
    public EventController(EventService service) { this.service = service; }

    @GetMapping public List<EventResponse> all() { return service.findAll(); }
    @GetMapping("/{id}") public EventResponse one(@PathVariable("id") Long id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@Valid @RequestBody EventRequest r) { return service.create(r); }

    @PostMapping("/{id}/reserve") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void reserve(@PathVariable("id") Long id, @RequestParam("seats") int seats) { service.reserve(id, seats); }
}
