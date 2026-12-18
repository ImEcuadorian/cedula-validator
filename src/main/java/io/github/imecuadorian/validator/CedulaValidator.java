package io.github.imecuadorian.validator;

import java.util.regex.Pattern;

public class CedulaValidator {

    private static final int IDENTIFICATION_LENGTH = 10;

    private static final int MIN_PROVINCE_CODE = 1;
    private static final int MAX_PROVINCE_CODE = 24;
    private static final int SPECIAL_PROVINCE_CODE = 30;

    private static final int THIRD_DIGIT_INDEX = 2;
    private static final int MAX_THIRD_DIGIT = 5;

    private static final int CHECK_DIGIT_INDEX = 9;
    private static final int MODULUS = 10;
    private static final int MAX_SINGLE_DIGIT = 9;

    private static final Pattern NUMERIC_PATTERN =
            Pattern.compile("[0-9]+");

    public boolean isValid(String identification) {
        return hasValidFormat(identification)
                && hasValidProvinceCode(identification)
                && hasValidThirdDigit(identification)
                && hasValidCheckDigit(identification);
    }

    private boolean hasValidFormat(String identification) {
        return identification != null
                && identification.length() == IDENTIFICATION_LENGTH
                && NUMERIC_PATTERN.matcher(identification).matches();
    }

    private boolean hasValidProvinceCode(String identification) {
        int provinceCode = Integer.parseInt(
                identification.substring(0, 2)
        );

        return (provinceCode >= MIN_PROVINCE_CODE
                && provinceCode <= MAX_PROVINCE_CODE)
                || provinceCode == SPECIAL_PROVINCE_CODE;
    }

    private boolean hasValidThirdDigit(String identification) {
        int thirdDigit = Character.getNumericValue(
                identification.charAt(THIRD_DIGIT_INDEX)
        );

        return thirdDigit <= MAX_THIRD_DIGIT;
    }

    private boolean hasValidCheckDigit(String identification) {
        int expectedCheckDigit = calculateCheckDigit(identification);

        int actualCheckDigit = Character.getNumericValue(
                identification.charAt(CHECK_DIGIT_INDEX)
        );

        return expectedCheckDigit == actualCheckDigit;
    }

    private int calculateCheckDigit(String identification) {
        int sum = 0;

        for (int i = 0; i < CHECK_DIGIT_INDEX; i++) {
            int digit = Character.getNumericValue(
                    identification.charAt(i)
            );

            int coefficient = i % 2 == 0 ? 2 : 1;

            int product = digit * coefficient;

            sum += product > MAX_SINGLE_DIGIT
                    ? product - MAX_SINGLE_DIGIT
                    : product;
        }

        return (MODULUS - (sum % MODULUS)) % MODULUS;
    }
}