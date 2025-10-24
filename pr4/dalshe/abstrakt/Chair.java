package ru.mirea.katerina.pr4.dalshe.abstrakt;

public class Chair extends Furniture {
        private double price;

    public Chair(String material, String color, double price) {
            super(material, color);
            this.price = price;
        }

        @Override
        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "Chair{" + super.toString() +
                    ", price=" + price +
                    '}';
        }
}
