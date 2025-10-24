package ru.mirea.katerina.pr4.dalshe.phone;

public class Main {
    public static void main(String[] args) {
        Phone phone1 = new Phone();
        Phone phone2 = new Phone("123-456-7890", "iPhone 15");
        Phone phone3 = new Phone("098-765-4321", "Samsung Galaxy S24", 0.18);

        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);

        phone1.receiveCall("Алексей");
        phone2.receiveCall("Мария", "555-123-4567");
        phone3.sendMessage("111-222-3333", "444-555-6666", "777-888-9999");
    }
}
