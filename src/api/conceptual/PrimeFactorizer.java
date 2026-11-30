package api.conceptual;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactorizer {

    private static final int SMALLEST_PRIME = 2;

    public List<PrimeFactor> findPrimeFactors(int number) {
        if (number < 1) {
            throw new IllegalArgumentException(
                    "Input must be a positive whole number: " + number);
        }
        List<PrimeFactor> primeFactors = new ArrayList<>();
        long remaining = number;

        for (long candidate = SMALLEST_PRIME;
             candidate * candidate <= remaining;
             candidate++) {
            int timesUsed = countDivisions(remaining, candidate);
            if (timesUsed > 0) {
                primeFactors.add(new PrimeFactor((int) candidate, timesUsed));
                remaining = divideOut(remaining, candidate, timesUsed);
            }
        }
        if (remaining > 1) {
            primeFactors.add(new PrimeFactor((int) remaining, 1));
        }
        return primeFactors;
    }

    private int countDivisions(long value, long factor) {
        int count = 0;
        while (value % factor == 0) {
            value /= factor;
            count++;
        }
        return count;
    }

    private long divideOut(long value, long factor, int times) {
        for (int i = 0; i < times; i++) {
            value /= factor;
        }
        return value;
    }
}