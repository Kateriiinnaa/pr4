package ru.mirea.katerina.pr4.dalshe.Employer;

public class Employer {
    protected String firstName, lastName;
    protected double income; // годовой доход

    public Employer(String firstName, String lastName, double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.income = income;
    }

    public double getIncome() {
        return income; // уже годовой
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}

