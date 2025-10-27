package org.example;

public class Person {
    @JsonField(name = "full_name")
    private final String name = "Иван Иванов";

    @JsonField(name = "user_age")
    private final int age = 30;

    private final String internalField = "hidden";

    //Геттеры и сеттеры для задания не нужны поэтому писать их не буду
}
