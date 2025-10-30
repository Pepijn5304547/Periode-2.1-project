package org.example.project21;

import javafx.scene.image.ImageView;

public class Shelf extends PlacetoBe{
    public static final String[] FOOD_TYPES = {
            "Pizza","Butter","Pepsi","Bread",
            "Cake", "Cheese", "Candy", "Cookie",
            "Fanta", "Fruit", "Ice", "Meat",
            "Chocolate", "Water", "Vegetable", "Sugar",
            "Tea", "Coffee", "Chips", "Milk"
    };

    private String itemName;
    private int itemAmount;
    private boolean isBeingFilled = false;


    public Shelf(String itemName, int itemAmount, String namePlace, int actionTime, int travelTime, int amountPeople, ImageView image) {
        super(namePlace, actionTime, travelTime, amountPeople, image);
        this.itemName = itemName;
        this.itemAmount = itemAmount;
    }

    public String getItemName() { return itemName; }
    public int getItemAmount() { return itemAmount; }

    public boolean isBeingFilled() { return isBeingFilled; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public int ItemAmount() { return itemAmount; }
    public void setItemAmount(int itemAmount) { this.itemAmount = itemAmount; }

}
