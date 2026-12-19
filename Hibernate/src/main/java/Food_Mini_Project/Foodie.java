package Food_Mini_Project;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Foodie {
    @Id
    private int foodId;
    private String foodName;
    private String category;
    private double price;
    private int quantity;
    private String restaurantName;
    private double rating;
    private boolean availability;
    private String city;

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Foodie{" +
                "foodId=" + foodId +
                ", foodName='" + foodName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", restaurantName='" + restaurantName + '\'' +
                ", rating=" + rating +
                ", availability=" + availability +
                ", city='" + city + '\'' +
                '}';
    }
}
