package org.example;

import java.time.Year;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;


public class FirstTwo {

    public static void runFirstTask() {
        System.out.println("Первое задание");

        int carNumber = 50;
        int yearBase = 2000;
        int yearRange = 26;
        int cutoff = 2015;
        Random random = new Random();
        int[] carYears = new int[carNumber];

        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = random.nextInt(yearRange) + yearBase;
        }

        int currentYear = Year.now().getValue();

        System.out.println("Машины, выпущенные после " + cutoff + " года:");
        for (int year : carYears) {
            if (year > cutoff) {
                System.out.println(year);
            }
        }
        double totalAge = 0;
        for (int year : carYears) {
            int age = currentYear - year;
            totalAge += age;
        }
        double averageAge = totalAge / carNumber;
        System.out.println("Средний возраст авто: " + averageAge + " лет");
    }

    public static void runSecondTask() {
        System.out.println("Второе задание");
        List<String> carModels = new ArrayList<>(12);
        carModels.add("Toyota Camry");
        carModels.add("BMW X5");
        carModels.add("Tesla Model S");
        carModels.add("Honda Civic");
        carModels.add("Tesla Model 3");
        carModels.add("BMW X3");
        carModels.add("Toyota Corolla");
        carModels.add("Tesla Model S");
        carModels.add("Audi A4");
        carModels.add("Nissan Ultima");
        carModels.add("Tesla Roadster");
        carModels.add("BMW X5");
        System.out.println("Исходный список моделей (с дубликатами):");
        System.out.println(carModels);
        Set<String> uniqueModelSet = new HashSet<>(carModels);
        List<String> uniqueModelsList = new ArrayList<>(uniqueModelSet);

        //Сортировка в обратном алфавитном порядке, не было сказано реализовывать свою))
        uniqueModelsList.sort(Collections.reverseOrder());
        System.out.println("Список после изменений:");
        System.out.println(uniqueModelsList);

        //Это если делать по пунктам. Если предполагалось что изменять нужно до удаления дубликатов,
        //то просто поднять этот код на 4 строчки выше
        for (int i = 0; i < uniqueModelsList.size(); i++) {
            String model = uniqueModelsList.get(i);
            if (model.contains("Tesla")) {
                uniqueModelsList.set(i, "ELECTRO_CAR");
            }
        }

        System.out.println("Убрали теслу:");
        System.out.println(uniqueModelsList);

        Set<String> finalSet = new HashSet<>(uniqueModelsList);
        System.out.println("Сохранили в Set:");
        System.out.println(finalSet);
    }
}