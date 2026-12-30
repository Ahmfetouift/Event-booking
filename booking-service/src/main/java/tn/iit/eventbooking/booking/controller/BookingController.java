package tn.iit.eventbooking.booking.controller;
import tn.iit.eventbooking.booking.dto.*;
import tn.iit.eventbooking.booking.service.BookingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;
    public BookingController(BookingService service) { this.service = service; }

    @GetMapping public List<BookingResponse> all() { return service.findAll(); }
    @GetMapping("/{id}") public BookingResponse one(@PathVariable("id") Long id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse create(@Valid @RequestBody BookingRequest r) { return service.create(r); }
}
