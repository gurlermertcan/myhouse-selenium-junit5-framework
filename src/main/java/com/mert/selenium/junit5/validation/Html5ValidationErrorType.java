package com.mert.selenium.junit5.validation;

public enum Html5ValidationErrorType {
    VALUE_MISSING("valueMissing"),
    TYPE_MISMATCH("typeMismatch"),
    PATTERN_MISMATCH("patternMismatch"),
    TOO_SHORT("tooShort"),
    TOO_LONG("tooLong"),
    RANGE_UNDERFLOW("rangeUnderflow"),
    RANGE_OVERFLOW("rangeOverflow"),
    STEP_MISMATCH("stepMismatch"),
    BAD_INPUT("badInput"),
    CUSTOM_ERROR("customError");

    private final String property;

    Html5ValidationErrorType(String property) {
        this.property = property;
    }

    public String getProperty() {
        return property;
    }
}