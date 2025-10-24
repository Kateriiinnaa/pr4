package ru.mirea.katerina.pr4.dalshe.Employer;

public class Main {
    public static void main(String[] args) {
        Employer[] staff = {
                new Employer("Егор", "Куплинов", 600_000),
                new Manager("Ирина", "Кучер", 700_000, 150_000)
        };

        for (Employer e : staff) {
            System.out.println(e + " доход: " + e.getIncome());
        }
    }
}
