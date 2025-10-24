package ru.mirea.katerina.pr4.dalshe.abstrakt;

public class Sofa extends Furniture{
    private double price;

    public Sofa(String material, String color, double price) {
        super(material, color);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Sofa{" + super.toString() +
                ", price=" + price +
                '}';
    }
}
