package tn.iit.eventbooking.booking.service;
import tn.iit.eventbooking.booking.client.*;
import tn.iit.eventbooking.booking.dto.*;
import tn.iit.eventbooking.booking.entity.Booking;
import tn.iit.eventbooking.booking.repository.BookingRepository;
import feign.FeignException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class BookingService {
    private final BookingRepository repo;
    private final UserClient users;
    private final EventClient events;
    public BookingService(BookingRepository repo, UserClient users, EventClient events) {
        this.repo = repo;
        this.users = users;
        this.events = events;
    }

    public List<BookingResponse> findAll() { return repo.findAll().stream().map(BookingResponse::from).toList(); }
    public BookingResponse findById(Long id) {
        return repo.findById(id).map(BookingResponse::from)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking " + id + " not found"));
    }
    public BookingResponse create(BookingRequest r) {
        call("User " + r.userId(), () -> users.check(r.userId()));
        call("Event " + r.eventId(), () -> events.reserve(r.eventId(), r.seats()));
        return BookingResponse.from(repo.save(new Booking(r.userId(), r.eventId(), r.seats())));
    }
    private void call(String what, Runnable request) {
        try {
            request.run();
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, what + " not found");
        } catch (FeignException.Conflict e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, what + ": not enough free seats");
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, what + ": service unavailable");
        }
    }
}
