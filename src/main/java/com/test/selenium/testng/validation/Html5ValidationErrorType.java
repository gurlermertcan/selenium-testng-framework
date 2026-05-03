package com.test.selenium.testng.validation;

public enum Html5ValidationErrorType {

    TOO_LONG("tooLong"),
    TOO_SHORT("tooShort"),
    TYPE_MISMATCH("typeMismatch"),
    VALUE_MISSING("valueMissing"),
    BAD_INPUT("badInput"),
    PATTERN_MISMATCH("patternMismatch"),
    RANGE_OVERFLOW("rangeOverflow"),
    RANGE_UNDERFLOW("rangeUnderflow"),
    STEP_MISMATCH("stepMismatch"),
    CUSTOM_ERROR("customError");

    private final String property;

    Html5ValidationErrorType(String property) {
        this.property = property;
    }

    public String getProperty() {
        return property;
    }
}
