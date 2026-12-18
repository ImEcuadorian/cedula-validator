package io.github.imecuadorian.validator;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CedulaValidatorTest {

    private final CedulaValidator validator =
            new CedulaValidator();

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

    @Test
    void shouldRejectIdentificationWithProvinceCodeAbove24() {
        assertFalse(validator.isValid("9910034065"));
    }

    @Test
    void shouldRejectIdentificationWithProvinceCodeZero() {
        assertFalse(validator.isValid("0010034065"));
    }

    @Test
    void shouldAcceptIdentificationWithSpecialProvinceCode() {
        assertTrue(validator.isValid("3010034068"));
    }

    @Test
    void shouldRejectIdentificationWithInvalidThirdDigit() {
        assertFalse(validator.isValid("1760034065"));
    }

    @Test
    void shouldAcceptIdentificationWithValidCheckDigit() {
        assertTrue(validator.isValid("1710034065"));
    }

    @Test
    void shouldRejectIdentificationWithInvalidCheckDigit() {
        assertFalse(validator.isValid("1710034064"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1710034065",
            "3010034068",
            "0100000009",
            "2400000002",
            "1750034066",
            "1700000001",
            "1800000000"
    })
    void shouldAcceptValidIdentifications(String identification) {
        assertTrue(validator.isValid(identification));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "123456789",
            "12345678901",
            "ABCDEFGHIJ",
            "171003406 ",
            "0000000000",
            "0010034064",
            "2510034065",
            "3110034067",
            "9910034066",
            "1760034064",
            "1710034064"
    })
    void shouldRejectInvalidIdentifications(String identification) {
        assertFalse(validator.isValid(identification));
    }
}