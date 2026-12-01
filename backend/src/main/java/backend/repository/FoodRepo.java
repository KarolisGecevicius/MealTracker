package backend.repository;

import backend.model.Food;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

//interface that saves finds and deletes entities, talks to postgreSQL
public interface FoodRepo extends JpaRepository<Food, Integer>
{
    //returns all foods from the database which have userId set as null
    // this means that these foods are built in for all users
    // or userId returns the foods added by the specific user
    List<Food> findByUserIdIsNullOrUserId(int userId);
}
