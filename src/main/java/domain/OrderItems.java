package domain;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Map;

@Data
public class OrderItems {
    @NotNull(message = "food items cannot be null")
    @NotEmpty(message = "food items cannot be empty")
    Map<Integer,Integer> foodItems;
    @NotBlank(message = "Restaurant selection strategy cannot be blank")
    String selectRestaurantBy;

}
