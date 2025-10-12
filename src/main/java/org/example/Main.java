package org.example;


import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        FirstTwo.runFirstTask();
        FirstTwo.runSecondTask();

        //2.3 - 2.4
        Car[] carsToAdd = {
                new Car("1HGBH41JXMN109186", "Civic", "Honda", 2020, 15000, 22000.0, CarType.SEDAN),
                new Car("WBAVA33598NL67021", "X3", "BMW", 2022, 12000, 45000.0, CarType.SUV),
                new Car("1HGBH41JXMN109186", "Civic Updated", "Honda", 2021, 18000, 23000.0, CarType.SEDAN), // Дубликат car1
                new Car("2T1BURHE0JC012345", "Camry", "Toyota", 2019, 25000, 20000.0, CarType.SEDAN),
                new Car("WBAVA33598NL67021", "X3 M Sport", "BMW", 2022, 11000, 50000.0, CarType.SUV), // Дубликат car2
                new Car("4T1B11HK7JU789012", "Prius", "Toyota", 2023, 8000, 28000.0, CarType.HATCHBACK),
                new Car("SCFBF04B67GS12345", "F-Type", "Jaguar", 2021, 55000, 65000.0, CarType.COUPE),
                new Car("SCFBF04B67GS12346", "XE", "Jaguar", 2018, 60000, 35000.0, CarType.SEDAN)
        };

        Set<Car> carSet = new HashSet<>();
        for (Car car : carsToAdd) {
            System.out.println("Попытка добавить " + car);
            boolean wasAdded = carSet.add(car);
            System.out.println("  Успешно добавлен? " + wasAdded);
        }

        System.out.println("Размер HashSet: " + carSet.size());

        List<Car> carList = new ArrayList<>(carSet);

        System.out.println("\nПо годам выпуска");
        List<Car> sortedByYearList = new ArrayList<>(carList); // Копию чтоб на дальнейшее не влияло
        Collections.sort(sortedByYearList);
        for (Car car : sortedByYearList) {
            System.out.println(car);
        }

        System.out.println("\nПробег меньше 50к");
        List<Car> filteredByMileageList = carList.stream()
                .filter(car -> car.getMileage() < 50000)
                .toList();
        for (Car car : filteredByMileageList) {
            System.out.println(car);
        }

        System.out.println("\nЦена по убыванию");
        List<Car> sortedByPriceList = filteredByMileageList.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .toList();
        for (Car car : sortedByPriceList) {
            System.out.println(car);
        }

        System.out.println("\nТоп 3 по цене");
        List<Car> top3 = sortedByPriceList.stream()
                .limit(3)
                .toList();
        for (int i = 0; i < top3.size(); i++) {
            System.out.println((i + 1) + ". " + top3.get(i));
        }

        System.out.println("\nСредний пробег");
        double averageMileage = carSet.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);
        System.out.println("Средний пробег: " + averageMileage + " км");

        System.out.println("\nГруппировка производителю");
        Map<String, List<Car>> carsByManufacturer = carSet.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        for (Map.Entry<String, List<Car>> entry : carsByManufacturer.entrySet()) {
            String manufacturer = entry.getKey();
            List<Car> cars = entry.getValue();
            System.out.println("Производитель: " + manufacturer);
            for (Car car : cars) {
                System.out.println("  " + car);
            }
        }


        //Допка
        CarDealership dealership = new CarDealership();
        Scanner scanner = new Scanner(System.in);

        for (Car car : carsToAdd) {
            System.out.println("Попытка добавить в автоцентр " + car);
            boolean wasAdded = dealership.addCar(car);
            System.out.println("  Успешно добавлен? " + wasAdded);
        }
        dealership.runMenu(scanner);
        scanner.close();
    }
}