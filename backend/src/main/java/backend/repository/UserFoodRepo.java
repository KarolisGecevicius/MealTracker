package backend.repository;

import backend.model.UserFood;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserFoodRepo extends JpaRepository<UserFood, Integer>
{
    List<UserFood> findByUserIdAndDate(int userId, LocalDate date);
    //Find a meal only if both user id and the owner id match
    // if a meal does not exist or belongs to someone else, return is empty
    Optional<UserFood> findByIdAndUserId(int id, int userId);
}
