package tn.iit.eventbooking.event.service;
import tn.iit.eventbooking.event.dto.*;
import tn.iit.eventbooking.event.entity.Event;
import tn.iit.eventbooking.event.repository.EventRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class EventService {
    private final EventRepository repo;
    public EventService(EventRepository repo) { this.repo = repo; }

    public List<EventResponse> findAll() { return repo.findAll().stream().map(EventResponse::from).toList(); }
    public EventResponse findById(Long id) {
        return repo.findById(id).map(EventResponse::from)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event " + id + " not found"));
    }
    public EventResponse create(EventRequest r) { return EventResponse.from(repo.save(new Event(r.title(), r.availableSeats()))); }

    @Transactional
    public void reserve(Long id, int seats) {
        findById(id);
        if (seats < 1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "seats must be at least 1");
        if (repo.reserve(id, seats) == 0)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Not enough free seats");
    }
}
