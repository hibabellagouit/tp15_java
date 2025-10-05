package com.example.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Annotation @Version utilisable sur une classe
@Retention(RetentionPolicy.RUNTIME)  // l'annotation sera disponible à l'exécution
@Target(ElementType.TYPE)             // utilisable uniquement sur les classes
public @interface Version {
    double value();  // un élément obligatoire de type double
}
