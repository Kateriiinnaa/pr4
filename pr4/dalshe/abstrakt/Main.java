package ru.mirea.katerina.pr4.dalshe.abstrakt;

public class Main {
    public static void main(String[] args) {

        FurnitureShop shop = new FurnitureShop();

        Chair chair1 = new Chair("Wood", "Brown", 150.0);
        Chair chair2 = new Chair("Plastic", "Black", 80.0);
        Table table = new Table("Glass", "Clear", 300.0);
        Sofa sofa = new Sofa("Fabric", "Gray", 500.0);

        shop.addFurniture(chair1);
        shop.addFurniture(chair2);
        shop.addFurniture(table);
        shop.addFurniture(sofa);

        System.out.println("Ассортимент мебели в магазине:");
        shop.displayFurniture();

        double totalPrice = shop.calculateTotalPrice();
        System.out.printf("Общая стоимость всей мебели: %.2f\n", totalPrice);
    }
}
