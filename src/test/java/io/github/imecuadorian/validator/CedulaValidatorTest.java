package io.github.imecuadorian.validator;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class CedulaValidatorTest {

    @Test
    void shouldRejectIdentificationWithInvalidLength() {
        CedulaValidator validator = new CedulaValidator();

        assertFalse(validator.isValid("123"));
    }
}