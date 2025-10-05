package com.example.annotations;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

public class LogProcessor {

    public static Object callWithLog(Object obj, String methodName, Object... params) {
        try {
            Method method = obj.getClass().getMethod(methodName, int.class, int.class);

            if (method.isAnnotationPresent(Loggable.class)) {
                System.out.println("Appel de la méthode: " + methodName);
                System.out.println("Heure: " + LocalDateTime.now());
                System.out.println("Paramètres: " + params[0] + ", " + params[1]);
            }

            Object result = method.invoke(obj, params);

            if (method.isAnnotationPresent(Loggable.class)) {
                System.out.println("Résultat: " + result);
            }

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
