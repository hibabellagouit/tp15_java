package com.example.annotations;

import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Bugs {
    Bug[] value();
}

@Repeatable(Bugs.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE) 
public @interface Bug {
    int id();                
    String description();      
    String status() default "OPEN"; 
}
