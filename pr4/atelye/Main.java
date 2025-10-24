package ru.mirea.katerina.pr4.atelye;

public class Main {
    public static void main(String[] args) {
        Clothes[] wardrobe = {
                new TShirt(Size.M, 20.99, "Красный"),
                new Pants(Size.L, 45.50, "Синий"),
                new Skirt(Size.S, 30.00, "Черный"),
                new Tie(Size.XS, 15.00, "Бордовый")
        };

        Atelier atelier = new Atelier();
        atelier.dressWomen(wardrobe);
        System.out.println();
        atelier.dressMan(wardrobe);
    }
}

