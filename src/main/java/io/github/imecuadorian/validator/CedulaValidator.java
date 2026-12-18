package io.github.imecuadorian.validator;

import java.util.regex.Pattern;

public class CedulaValidator {

    private static final int IDENTIFICATION_LENGTH = 10;

    private static final Pattern NUMERIC_PATTERN =
            Pattern.compile("[0-9]+");

    public boolean isValid(String identification) {
        return identification != null
                && identification.length() == IDENTIFICATION_LENGTH
                && NUMERIC_PATTERN.matcher(identification).matches();
    }
}
