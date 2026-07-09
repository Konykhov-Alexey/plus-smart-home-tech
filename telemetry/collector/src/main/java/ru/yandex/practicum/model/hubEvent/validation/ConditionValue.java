package ru.yandex.practicum.model.hubEvent.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ru.yandex.practicum.model.hubEvent.ConditionType;
import ru.yandex.practicum.model.hubEvent.ScenarioCondition;

import java.util.Set;

public class ConditionValue implements ConstraintValidator<ValueValidator, ScenarioCondition> {

    private static final Set<ConditionType> BOOLEAN_CONDITION_TYPES = Set.of(ConditionType.MOTION, ConditionType.SWITCH);

    @Override
    public boolean isValid(ScenarioCondition condition, ConstraintValidatorContext context) {
        ConditionType type = condition.getType();
        Object value = condition.getValue();
        if (type == null || value == null) {
            return true;
        }
        return BOOLEAN_CONDITION_TYPES.contains(type) ? value instanceof Boolean : value instanceof Integer;
    }
}
