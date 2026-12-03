package domain;

import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;


public class FoodMenu {
    @NegativeOrZero(message = "Menu ID must be a non-negative integer")
    Integer id;
    @NotBlank(message = "Menu name cannot be blank")
    private String menuName;
    @PositiveOrZero(message = "Price must be a non-negative value")
    private double price;

    public FoodMenu(Integer id, String menuName, double price) {
        if(id == null || id < 0 || menuName == null || menuName.isBlank() || price < 0.0) {
            throw new IllegalArgumentException("Invalid food menu details provided");
        }
        this.id = id;
        this.menuName = menuName;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }
    public String getMenuName() {
        return menuName;
    }

    public double getPrice() {
        return price;
    }

}
