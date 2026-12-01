package backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import backend.model.Food;
import backend.model.User;
import backend.repository.FoodRepo;
import backend.repository.UserRepo;
import jakarta.transaction.Transactional;

@Service
public class FoodService 
{
    private final FoodRepo foodRepo;
    private final UserRepo userRepo;

    public FoodService(FoodRepo foodRepo, UserRepo userRepo)
    {
        this.foodRepo=foodRepo;
        this.userRepo=userRepo;
    }

    //helper, returns user based on their email
    private User getUserByEmail(String email)
    {
        User user = userRepo.findByEmail(email);
        if(user == null) 
        {
            throw new IllegalArgumentException("No user exists with such email");
        }
        return user;
    }

    //returns built in foods and logged in users custom foods
    //others users custom foods are not included
    public List<Food> getFoodsForUser(String email)
    {
        User user = userRepo.findByEmail(email);
        return foodRepo.findByUserIdIsNullOrUserId(user.getId());
    }

    @Transactional 
    public Food addCustomFood(String email, Food food)
    {
        User user = getUserByEmail(email);
        food.setUserId(user.getId());
        return foodRepo.save(food);
    }
}
