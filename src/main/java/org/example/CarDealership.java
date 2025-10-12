package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {

    private final List<Car> cars;

    public CarDealership() {
        this.cars = new ArrayList<>();
    }

    public boolean addCar(Car car) {
        if (car == null) {
            System.out.println("Ошибка: Попытка добавить null машину.");
            return false;
        }
        for (Car existingCar : cars) {
            if (existingCar.getVIN().equals(car.getVIN())) {
                System.out.println("Машина с VIN " + car.getVIN() + " уже существует в автоцентре. Добавление отменено.");
                return false;
            }
        }
        boolean added = cars.add(car);
        //ideшка орет, а вдруг что-то вылезет все равно??? Список сожрет например всю оперативку
        if (added) {
            System.out.println("Машина добавлена: " + car);
        }
        return added;
    }

    public List<Car> findCarsByManufacturer(String manufacturer) {
        if (manufacturer == null) {
            System.out.println("Ошибка: Производитель не может быть null.");
            return new ArrayList<>();
        }
        return cars.stream()
                .filter(car -> manufacturer.equalsIgnoreCase(car.getManufacturer()))
                .toList();
    }

    public double getAveragePriceByType(CarType type) {
        if (type == null) {
            System.out.println("Ошибка: Тип машины не может быть null.");
            return 0.0;
        }
        return cars.stream()
                .filter(car -> type.equals(car.getType()))
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }

    public List<Car> getCarsSortedByYear() {
        List<Car> sortedCars = new ArrayList<>(cars);
        Collections.sort(sortedCars);
        return sortedCars;
    }

    public void printStatistics() {
        System.out.println("\n+++++Статистика Автоцентра+++++");

        Map<CarType, Long> countByType = cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
        System.out.println("Количество машин по типам:");
        for (Map.Entry<CarType, Long> entry : countByType.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }

        if (cars.isEmpty()) {
            System.out.println("Автоцентр пуст.");
            return;
        }

        Car oldestCar = cars.stream()
                .min(Comparator.comparingInt(Car::getYear))
                .orElse(null);

        Car newestCar = cars.stream()
                .max(Comparator.comparingInt(Car::getYear))
                .orElse(null);

        System.out.println("Самая старая машина: " + oldestCar);
        System.out.println("Самая новая машина: " + newestCar);
        System.out.println("++++++++++++++++++++++++++++\n");
    }

    // Метод для отображения меню
    private static void printMenu() {
        System.out.println("\n+++АВТОЦЕНТР+++");
        System.out.println("1. Добавить машину");
        System.out.println("2. Найти машины по производителю");
        System.out.println("3. Средняя цена по типу");
        System.out.println("4. Показать все машины (отсортированные по году)");
        System.out.println("5. Показать статистику");
        System.out.println("6. Выйти");
        System.out.print("Выберите опцию (1-6): ");
    }
    //Без этой штуки неоч
    private Set<String> getAvailableManufacturers() {
        return cars.stream()
                .map(Car::getManufacturer)
                .collect(Collectors.toSet());
    }

    public void runMenu(Scanner scanner) {
        CarType[] types = CarType.values();
        while (true) {
            printMenu();
            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Некорректный ввод. Пожалуйста, введите число.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Введите VIN: ");
                    String vin = scanner.nextLine();
                    System.out.print("Введите модель: ");
                    String model = scanner.nextLine();
                    System.out.print("Введите производителя: ");
                    String manufacturer = scanner.nextLine();

                    System.out.print("Введите год: ");
                    int year;
                    if (scanner.hasNextInt()) {
                        year = scanner.nextInt();
                        scanner.nextLine();
                        int currentYear = java.time.Year.now().getValue();
                        if (year > currentYear) {
                            System.out.println("Год не может быть больше текущего (" + currentYear + "). Возврат в меню.");
                            break;
                        }
                    } else {
                        System.out.println("Некорректный ввод года. Возврат в меню.");
                        scanner.nextLine();
                        break;
                    }

                    System.out.print("Введите пробег: ");
                    int mileage;
                    if (scanner.hasNextInt()) {
                        mileage = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        System.out.println("Некорректный ввод пробега. Возврат в меню.");
                        scanner.nextLine();
                        break;
                    }

                    System.out.print("Введите цену: ");
                    double price;
                    String priceInput = scanner.nextLine();
                    try {
                        price = Double.parseDouble(priceInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректный ввод цены. Возврат в меню.");
                        break;
                    }

                    System.out.print("Введите тип (");
                    for (int i = 0; i < types.length; i++) {
                        System.out.print(types[i]);
                        if (i < types.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.print("): ");
                    String typeStr = scanner.nextLine().toUpperCase();
                    CarType type;
                    try {
                        type = CarType.valueOf(typeStr);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Некорректный тип машины. Машина не добавлена.");
                        break;
                    }
                    Car newCar = new Car(vin, model, manufacturer, year, mileage, price, type);
                    this.addCar(newCar);
                    break;
                case 2:
                    System.out.println("Доступные производители: " + getAvailableManufacturers());
                    System.out.print("Введите 0 для возврата в меню или введите производителя для продолжения: ");
                    String input = scanner.nextLine();
                    if ("0".equals(input)) {
                        break;
                    }
                    List<Car> foundCars = this.findCarsByManufacturer(input);
                    System.out.println("Найдено " + foundCars.size() + " машин(ы) производителя " + input + ":");
                    for (Car car : foundCars) {
                        System.out.println("  " + car);
                    }
                    break;
                case 3:
                    System.out.print("Доступные типы (");
                    for (int i = 0; i < types.length; i++) {
                        System.out.print(types[i]);
                        if (i < types.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.print("): ");
                    System.out.print("Введите 0 для возврата в меню или выберите тип для продолжения: ");
                    if (scanner.nextLine().equals("0")) {
                        break;
                    }
                    String typeStrAvg = scanner.nextLine().toUpperCase();
                    CarType typeAvg;
                    try {
                        typeAvg = CarType.valueOf(typeStrAvg);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Некорректный тип машины.");
                        break;
                    }
                    double avgPrice = this.getAveragePriceByType(typeAvg);
                    System.out.printf("Средняя цена для типа %s: %.2f%n", typeAvg, avgPrice);
                    break;
                case 4:
                    List<Car> sortedCars = this.getCarsSortedByYear();
                    System.out.println("Все машины (отсортированы по году выпуска, от новых к старым):");
                    for (Car car : sortedCars) {
                        System.out.println("  " + car);
                    }
                    break;
                case 5:
                    this.printStatistics();
                    break;
                case 6:
                    System.out.println("Выход из программы.");
                    return;
                default:
                    System.out.println("Некорректный выбор. Пожалуйста, введите число от 1 до 6.");
            }
        }
    }

}