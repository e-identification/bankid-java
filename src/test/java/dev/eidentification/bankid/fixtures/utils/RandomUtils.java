package dev.eidentification.bankid.fixtures.utils;

import java.util.Random;

public final class RandomUtils {

    private static final Random RANDOM = new Random();

    private RandomUtils() {

    }

    public static int between(final int lowerBound, final int higherBound) {
        return RANDOM.nextInt(higherBound - lowerBound) + lowerBound;
    }

}
