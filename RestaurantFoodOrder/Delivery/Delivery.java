// File: Delivery/Delivery.java
package Delivery;

import Restaurant.Order;
import Restaurant.Restaurant;

public class Delivery {
    public void processDelivery(Restaurant restaurant, Order order) {
        System.out.println("Processing delivery for order #" + order.getOrderId() + " from " + restaurant.getName());
    }
}