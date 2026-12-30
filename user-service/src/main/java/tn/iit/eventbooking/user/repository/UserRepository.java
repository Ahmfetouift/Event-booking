package tn.iit.eventbooking.user.repository;
import tn.iit.eventbooking.user.entity.User;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {}
