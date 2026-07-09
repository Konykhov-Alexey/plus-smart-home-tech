package ru.yandex.practicum.model.hubEvent.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ConditionValue.class)
public @interface ValueValidator {

    String message() default "Для типов MOTION и SWITCH значение должно быть (Boolean), для остальных — (Integer).";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
