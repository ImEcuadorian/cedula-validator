package io.github.imecuadorian.validator;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class CedulaValidatorTest {

    @Test
    void shouldRejectIdentificationWithInvalidLength() {
        CedulaValidator validator = new CedulaValidator();

        assertFalse(validator.isValid("123"));
    }

    @Test
    void shouldRejectIdentificationWithNonNumericCharacters() {
        CedulaValidator validator = new CedulaValidator();

        assertFalse(validator.isValid("171003406A"));
    }

    @Test
    void shouldRejectNullIdentification() {
        CedulaValidator validator = new CedulaValidator();

        assertFalse(validator.isValid(null));
    }
}