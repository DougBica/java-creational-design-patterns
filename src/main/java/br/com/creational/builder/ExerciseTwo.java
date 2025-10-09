package br.com.creational.builder;

public class ExerciseTwo {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");
        sb.append("Hello World");
        sb.append("Hello World");
        System.out.println(sb);

        ComputerTelescoping computerTel = new ComputerTelescoping(HDD.DEFAULT, RAM.DEFAULT, true, false);
        System.out.println(computerTel.getDiskSize());
        System.out.println(computerTel.getRamSize());
        System.out.println(computerTel.isHasGigabitWifi());
        System.out.println(computerTel.isHasUsbc());


        Computer.ComputerBuilder builder = new Computer.ComputerBuilder();
        builder.addHdd(HDD.MAX).addRam(RAM.MAX).hasGigabitWifi(true).hasUsbc(true);
        Computer computer = builder.build();
        System.out.println(computer.getDiskSize());
        System.out.println(computer.getRamSize());
        System.out.println(computer.isHasGigabitWifi());
        System.out.println(computer.isHasUsbc());
    }
}
