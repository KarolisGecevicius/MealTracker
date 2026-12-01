package backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

@Entity // the shape of the data mirrors the database table
@Table(name="meal_nutrition")
public class Food 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //automatically generates id
    private int id;
    //null - means that this is a built-in food
    //not null - means that this is a custom entry by a user, usable only by that user by their usedId
    @Column(name="user_id")
    private Integer userId; // Integer so it can be null
    @NotBlank 
    private String name;
    @PositiveOrZero 
    private double calories;
    @PositiveOrZero 
    private double carbs;
    @PositiveOrZero 
    private double fat;
    @PositiveOrZero 
    private double protein;

    public Food()
    {

    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public Integer getUserId() {return userId;}
    public void setUserId(Integer userId) {this.userId=userId;}
    
    public void setName(String name)
    {
        this.name=name;
    }

    public double getCalories()
    {
        return calories;
    }
    
    public void setCalories(double calories)
    {
        this.calories=calories;
    }

    public double getCarbs()
    {
        return carbs;
    }
    
    public void setCarbs(double carbs)
    {
        this.carbs=carbs;
    }
    
    public double getFat()
    {
        return fat;
    }
    
    public void setFat(double fat)
    {
        this.fat=fat;
    }

    public double getProtein()
    {
        return protein;
    }
    
    public void setProtein(double protein)
    {
        this.protein=protein;
    }
}

