package tn.iit.eventbooking.user.service;
import tn.iit.eventbooking.user.dto.*;
import tn.iit.eventbooking.user.entity.User;
import tn.iit.eventbooking.user.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public List<UserResponse> findAll() { return repo.findAll().stream().map(UserResponse::from).toList(); }
    public UserResponse findById(Long id) {
        return repo.findById(id).map(UserResponse::from)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + id + " not found"));
    }
    public UserResponse create(UserRequest r) { return UserResponse.from(repo.save(new User(r.name(), r.email()))); }
}
