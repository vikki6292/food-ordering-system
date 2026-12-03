package domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Rating {
    @NotNull(message = "Restaurant ID cannot be null")
    private int restaurantId;
    @NotNull(message = "Restaurant ID cannot be null")
    private int rateScore;
    private String rateComment;
}
