package com.casekaro.utils;

public class PriceValidator {

    public static void validatePriceOrder(int hard, int soft, int glass) {
        assert glass > soft;
        assert soft > hard;
    }

    public static int calculateTotal(int hard, int soft, int glass) {
        return hard + soft + glass;
    }
}
