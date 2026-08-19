import Restaurant.Restaurant;
import Restaurant.Order;
import Delivery.Delivery;

public class Main {
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("    RESTAURANT FOOD ORDER SYSTEM    ");
        System.out.println("====================================");

        Restaurant restaurant = new Restaurant(
            101, "Grand Feast Restaurant", "Coimbatore",
            "Pizza", 250,
            "Burger", 150,
            "Pasta", 200
        );

        restaurant.displayRestaurantDetails();
        System.out.println();

        Order order = new Order(5001, "Sree Balaji S", "Pizza", 2, 250);
        order.calculateOrderAmount();
        order.displayOrderDetails();

        System.out.println("\n------------------------------------");
        System.out.println("Direct access restaurant.restId -> compiler error (private field)");
        System.out.println("Using getter restaurant.getRestId() -> " + restaurant.getRestId());
        System.out.println();

        System.out.println("Changing restaurant name using setter: restaurant.setName(\"Grand Feast Express\")");
        restaurant.setName("Grand Feast Express");
        System.out.println("------------------------------------");

        restaurant.displayRestaurantDetails();

        System.out.println();
        Delivery delivery = new Delivery();
        delivery.processDelivery(restaurant, order);
    }
}