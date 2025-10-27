package org.example;
import java.util.function.*;


public class Main {
    public static void main(String[] args) {
        Printable printable = () -> System.out.println("Что-то типо такого?");
        printable.print();
        // 2
        System.out.println(2);
        Predicate<String> notNull = s -> s != null;
        Predicate<String> notEmpty = s -> !s.isEmpty();
        Predicate<String> valid = notNull.and(notEmpty);

        System.out.println(valid.test("Hello"));
        System.out.println(valid.test(""));
        System.out.println(valid.test(null));

        // 3, про регистр ничего не было сказано, так что будет четко как в тз: Заглавные буквы
        System.out.println(3);
        Predicate<String> startsWithJN = s -> s.startsWith("J") || s.startsWith("N");
        Predicate<String> endsWithA = s -> s.endsWith("A");
        Predicate<String> checkString = startsWithJN.and(endsWithA);

        System.out.println(checkString.test("Java"));
        System.out.println(checkString.test("javA"));
        System.out.println(checkString.test("JavA"));
        System.out.println(checkString.test("NASA"));

        // 4
        System.out.println(4);
        Consumer<HeavyBox> shipped = box -> System.out.println("Отгрузили ящик с весом " + box.getWeight());
        Consumer<HeavyBox> sent = box -> System.out.println("Отправляем ящик с весом " + box.getWeight());
        Consumer<HeavyBox> processBox = shipped.andThen(sent);

        processBox.accept(new HeavyBox(50));

        // 5
        System.out.println(5);
        Function<Integer, String> numberSign = n -> {
            if (n > 0) return "Положительное число";
            if (n < 0) return "Отрицательное число";
            return "Ноль";
        };

        System.out.println(numberSign.apply(5));
        System.out.println(numberSign.apply(-3));
        System.out.println(numberSign.apply(0));

        // 6
        System.out.println(6);
        Supplier<Integer> randomSupplier = () -> (int) (Math.random() * 11);
        System.out.println("Случайное число: " + randomSupplier.get());

        // Второе
        System.out.println("ВТОРОЕ ЗАДАНИЕ:");
        DeprecatedChecker.check(OldService.class);

        Person person = new Person();
        System.out.println(JsonSerializer.serialize(person));
    }
}