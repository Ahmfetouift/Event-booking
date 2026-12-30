package tn.iit.eventbooking.booking.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "user-service", url = "${user.url:http://localhost:8081}")
public interface UserClient {
    @GetMapping("/api/users/{id}")
    void check(@PathVariable("id") Long id);
}
