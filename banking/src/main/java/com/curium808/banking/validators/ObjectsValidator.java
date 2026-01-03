package com.curium808.banking.validators;

import com.curium808.banking.Exceptions.ObjectsValidationException;
import jakarta.validation.*;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ObjectsValidator<T> {

    private final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
    private final Validator validator = factory.getValidator();

    public void validate(T ObjectToValidate) {
        Set<ConstraintViolation<T>> violations = validator.validate(ObjectToValidate);
        if (!violations.isEmpty()) {
            Set<String> violationMessages = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.toSet());
            throw new ObjectsValidationException(violationMessages, ObjectToValidate.getClass().getName());
        }
    }
}
