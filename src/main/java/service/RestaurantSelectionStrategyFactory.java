package service;

enum RestaurantSelectionStrategyType {
    HIGHEST_RATING,
    LOWEST_COST,
    HIGHEST_CAPACITY
}

public class RestaurantSelectionStrategyFactory {
    

    public RestaurantSelectionStrategy getRestaurantSelectionStrategy(String strategyType) {
        switch (strategyType) {
            case "RestaurantSelectionStrategyType.HIGHEST_CAPACITY ":
                return new MaximumCapacityStrategy();
            case "RestaurantSelectionStrategyType.LOWEST_COST":
                return new LowestCostStrategy();
            case "RestaurantSelectionStrategyType.HIGHEST_RATING":
                return new HighestRatingStrategy();
            default:
                throw new IllegalArgumentException("Invalid strategy type: " + strategyType);
        }
    }

}
