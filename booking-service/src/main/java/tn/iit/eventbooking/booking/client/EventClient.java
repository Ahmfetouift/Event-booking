package tn.iit.eventbooking.booking.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "event-service", url = "${event.url:http://localhost:8082}")
public interface EventClient {
    @PostMapping("/api/events/{id}/reserve")
    void reserve(@PathVariable("id") Long id, @RequestParam("seats") int seats);
}
