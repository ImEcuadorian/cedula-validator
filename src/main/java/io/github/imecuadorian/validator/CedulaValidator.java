package io.github.imecuadorian.validator;

public class CedulaValidator {

    private static final int IDENTIFICATION_LENGTH = 10;

    public boolean isValid(String identification) {
        return identification.length() == IDENTIFICATION_LENGTH;
    }
}
