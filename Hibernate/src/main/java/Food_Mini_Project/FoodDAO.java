package Food_Mini_Project;

import java.util.List;

public interface FoodDAO {
    List<Foodie> displayAllRecords();
    List<String> displayOnlyFoodNames();
    List<Foodie> displayVegFoods();
    List<Foodie> displayFoodsGreaterThan200();
    List<Foodie> displayFoodsCurrentlyAvailable();
    List<Foodie> displayFoodsQuantityLessThan10();
    List<Foodie> displayFoodsRatingOver4();
    List<Foodie> displayFoodByRestaurant(String restaurantName);
    List<Foodie> displayFoodsBetween100And300();
}
