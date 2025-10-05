package com.example.annotations;

import java.lang.reflect.Method;

public class SecurityProcessor {

    public static void callIfRole(Object obj, String methodName, String currentRole) {
        try {
            Method method = obj.getClass().getMethod(methodName);

            if (method.isAnnotationPresent(RequiresRole.class)) {
                RequiresRole annotation = method.getAnnotation(RequiresRole.class);
                if (!annotation.value().equals(currentRole)) {
                    System.out.println("Accès refusé. Rôle requis: " + annotation.value());
                    return;
                }
            }

            method.invoke(obj);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
