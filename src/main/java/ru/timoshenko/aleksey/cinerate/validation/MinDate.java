package ru.timoshenko.aleksey.cinerate.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value = {ElementType.FIELD, ElementType.PARAMETER})
@Retention(value = RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MinDateValidator.class)
public @interface MinDate {
    String value() default "1895-12-28";
    String message() default "Дата выхода фильма не может быть раньше ${value}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
