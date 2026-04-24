package org.example.service;

import org.example.model.Discountable;
import org.example.model.Food;

public class ShoppingCart {

    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPriceWithoutDiscount() {
        double totalPrice = 0;

        for (Food item : items) {
            totalPrice += item.getAmount() * item.getPrice();
        }

        return totalPrice;
    }

    public double getTotalPriceWithDiscount() {
        double totalPrice = 0;

        for (Food item : items) {
            double itemPrice = item.getAmount() * item.getPrice();

            if (item instanceof Discountable) {
                double discount = ((Discountable) item).getDiscount();
                itemPrice = itemPrice - itemPrice * discount / 100;
            }

            totalPrice += itemPrice;
        }

        return totalPrice;
    }

    public double getVegetarianTotalPriceWithoutDiscount() {
        double totalPrice = 0;

        for (Food item : items) {
            if (item.isVegetarian()) {
                totalPrice += item.getAmount() * item.getPrice();
            }
        }

        return totalPrice;
    }
}
