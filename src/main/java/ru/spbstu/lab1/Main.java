package ru.spbstu.lab1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero(new WalkingStrategy());

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nВыберите способ перемещения:");
                System.out.println("1. Пешком");
                System.out.println("2. На лошади");
                System.out.println("3. Полёт");
                System.out.println("0. Выход");
                System.out.print("Ваш выбор: ");

                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1" -> hero.setStrategy(new WalkingStrategy());
                    case "2" -> hero.setStrategy(new HorseStrategy());
                    case "3" -> hero.setStrategy(new FlyingStrategy());
                    case "0" -> {
                        return;
                    }
                    default -> {
                        System.out.println("Некорректный выбор.");
                        continue;
                    }
                }

                System.out.print("Начальная точка: ");
                String from = scanner.nextLine().trim();

                System.out.print("Конечная точка: ");
                String to = scanner.nextLine().trim();

                if (from.isEmpty() || to.isEmpty()) {
                    System.out.println("Точки не должны быть пустыми.");
                    continue;
                }

                System.out.println(hero.move(from, to));
            }
        }
    }
}
