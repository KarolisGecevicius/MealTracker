package backend.controller;

import backend.model.Food;
import backend.repository.FoodRepo;
import backend.services.FoodService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

// controllers is the connection to the frontend, defines the urls, receives http requests
// passess the data to the service and returns as an http response
// only the controller is responsible for commmunication with the frontend
@RestController
@RequestMapping("/foods")
public class FoodController {
    private final FoodService service;

    public FoodController(FoodService service)
    {
        this.service=service;
    }


    //GET /foods -> gets built in foods and the logged in users custom foods
    //@RequestParam tells Spring to take value from the URL's query string and pass it to the method
    //as a parameter
    @GetMapping
    public List<Food> getFoods(@RequestParam String email)
    {
        return service.getFoodsForUser(email);
    }

    //POST /foods -> creates a custom food for the logged in user
    //@RequestBody turns the JSON into a food object
    @PostMapping 
    public Food addFood(@RequestBody Food food, @RequestParam String email)
    {
        return service.addCustomFood(email, food);
    }
}
