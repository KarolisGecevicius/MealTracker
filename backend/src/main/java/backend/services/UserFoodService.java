package backend.services;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import backend.model.User;
import backend.model.Food;
import backend.model.UserFood;
import backend.repository.FoodRepo;
import backend.repository.UserFoodRepo;
import backend.repository.UserRepo;
import org.springframework.transaction.annotation.Transactional;


@Service // validations checks and calculations, uses repository to read and write data
public class UserFoodService
{
    private final UserFoodRepo userFoodRepo;
    private final UserRepo userRepo;
    private final FoodRepo foodRepo;

    //repository is needed to reach the database
    public UserFoodService(UserFoodRepo userFoodRepo, UserRepo userRepo, FoodRepo foodRepo) 
    {
        this.userFoodRepo = userFoodRepo;
        this.userRepo = userRepo;
        this.foodRepo= foodRepo;
    }

    private User getUserByEmail(String email)
    {
        User user = userRepo.findByEmail(email);
        if(user==null)
        {
            throw new IllegalArgumentException("No user with such email");
        }
        return user;
    }

    public List<UserFood> getMealsForDay( LocalDate date, String email)
    {
        User user = getUserByEmail(email);
        return userFoodRepo.findByUserIdAndDate(user.getId(), date);
    }

    @Transactional // runs the method as a whole unit if smth fails undo everything
    public UserFood addMeal(String email, UserFood meal)
    {
        User user = getUserByEmail(email);
        
        if(meal.getDate()==null) //check if a date is sent
        {
            meal.setDate(LocalDate.now()); // if not use todays date
        }
        meal.setId(0); // if frotend sends some kind of id and some food exists with that id 
        // we set the sent id to 0 so it does not overwrite it
        // set userId based on what user is logged in
        
        meal.setUserId(user.getId());
        return userFoodRepo.save(meal);
    }    

    @Transactional 
    public void deleteMeal(int id, String email)
    {
        User user = getUserByEmail(email);
        UserFood meal = userFoodRepo.findById(id).orElseThrow(() -> new RuntimeException("Meal not found"));
        if(meal.getUserId()!=user.getId()) // check if the meal belongs to the correct user
        {
            throw new RuntimeException("Wrong meal");
        }
        userFoodRepo.delete(meal);
    }


}