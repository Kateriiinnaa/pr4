package ru.mirea.katerina.pr4.dalshe.library;

public class Main {
    public static void main(String[] args) {
        Reader r = new Reader("Петров В.В.", "123", "Физфак", "01.01.1990", "555-555");

        r.takeBook(3);
        r.takeBook("Приключения", "Словарь", "Энциклопедия");

        Book b1 = new Book("Приключения", "Иванов");
        Book b2 = new Book("Словарь", "Петров");
        r.takeBook(b1, b2);

        r.returnBook(2);
        r.returnBook("Алгебра", "Геометрия");
        r.returnBook(b1, b2);
    }
}
