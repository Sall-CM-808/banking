package com.curium808.banking.Exceptions;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Set;

@RequiredArgsConstructor
@Getter
public class ObjectsValidationException extends RuntimeException{
    private final Set<String> violations;

    private final String violationSource;

}
