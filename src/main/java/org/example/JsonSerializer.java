package org.example;

import java.lang.reflect.Field;

public class JsonSerializer {

    public static String serialize(Object obj) {
        if (obj == null) return "{}";
        //Эх, class запривачено :(
        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();
        StringBuilder json = new StringBuilder("{");

        boolean first = true;
        for (Field field : fields) {
            if (field.isAnnotationPresent(JsonField.class)) {
                field.setAccessible(true);
                JsonField ann = field.getAnnotation(JsonField.class);
                String jsonName = ann.name();

                Object value;
                try {
                    value = field.get(obj);
                } catch (IllegalAccessException e) {
                    continue;
                }

                if (!first) json.append(", ");
                json.append("\"").append(jsonName).append("\": ");

                if (value instanceof String) {
                    json.append("\"").append(value).append("\"");
                } else {
                    json.append(value);
                }

                first = false;
            }
        }

        json.append("}");
        return json.toString();
    }
}