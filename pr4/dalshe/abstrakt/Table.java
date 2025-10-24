package ru.mirea.katerina.pr4.dalshe.abstrakt;

public class Table extends Furniture{
    private double price;

    public Table(String material, String color, double price) {
        super(material, color);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Table{" + super.toString() +
                ", price=" + price +
                '}';
    }
}
