package backend.model;

import java.time.LocalDate;
import backend.enums.Category;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name="user_meals")
public class UserFood 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //automatically generates id
    private int id;
    private int userId;

    @NotBlank
    private String name;
    
    @PositiveOrZero(message = "Calories must be zero or more") // calories must not be negative
    private double calories;

    @PositiveOrZero(message = "Carbs must be zero or more") // carbs must not be negative
    private double carbs;

    @PositiveOrZero(message = "Fat must be zero or more") // fat must not be negative
    private double fat;

    @PositiveOrZero(message = "Protein must be zero or more") // protein must not be negative
    private double protein;

    @NotNull 
    private LocalDate date;

    @Positive(message = "Quantity must be positive")
    private double quantity;

    @Enumerated(EnumType.STRING) // instead of storing integer indexes, it stores a string
    @NotNull // must not be null
    private Category category;

    public UserFood()
    {

    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id=id;
    }

    public int getUserId()
    {
        return userId;
    }

    public void setUserId(int userId)
    {
        this.userId=userId;
    }

    public String getName()
    {
        return name;
    }
    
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

    public LocalDate getDate()
    {
        return date;
    }

    public void setDate(LocalDate date)
    {
        this.date=date;
    }

    public double getQuantity()
    {
        return quantity;
    }

    public void setQuantity(double quantity)
    {
        this.quantity=quantity;
    }

    public Category getCategory()
    {
        return category;
    }

    public void setCategory(Category category)
    {
        this.category=category;
    }
}

