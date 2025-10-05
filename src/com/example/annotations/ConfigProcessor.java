package com.example.annotations;

import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Properties;

public class ConfigProcessor {

    public static void inject(Object obj, String fichierProperties) {
        try {
            Properties props = new Properties();
            props.load(new FileInputStream(fichierProperties));

            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.isAnnotationPresent(ConfigValue.class)) {
                    ConfigValue annotation = field.getAnnotation(ConfigValue.class);
                    String value = props.getProperty(annotation.key());
                    field.setAccessible(true);
                    field.set(obj, value);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
