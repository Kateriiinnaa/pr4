package ru.mirea.katerina.pr4.computer;

public class Main {
    public static void main(String[] args) {
        Processor intelCore = new Processor("Intel Core i7-12700K", 12, 3.6);
        Memory ddr5 = new Memory(32, "DDR5");
        Monitor lg = new Monitor("LG UltraFine 27MD5KL", 5120, 2880, 27.0);

        Computer myComputer = new Computer(Brand.DELL, intelCore, ddr5, lg);
        System.out.println(myComputer);
    }
}
