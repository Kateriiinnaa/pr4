package ru.mirea.katerina.pr4.dalshe.abstrakt;
import java.util.ArrayList;
public class FurnitureShop {
    private ArrayList<Furniture> furnitureList;

    public FurnitureShop() {
        furnitureList = new ArrayList<>();
    }

    public void addFurniture(Furniture furniture) {
        furnitureList.add(furniture);
    }

    public void displayFurniture() {
        for (Furniture furniture : furnitureList) {
            System.out.println(furniture);
        }
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (Furniture furniture : furnitureList) {
            total += furniture.getPrice();
        }
        return total;
    }
}
