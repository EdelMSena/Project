package api.conceptual;

import java.util.ArrayList;
import java.util.List;

/** Finds the prime factors of a positive whole number. */
public class PrimeFactorizer {

    private static final int SMALLEST_PRIME = 2;

    /** Returns each prime factor (smallest first) with how many times it was used. */
    public List<PrimeFactor> findPrimeFactors(int number) {
        if (number < 1) {
            throw new IllegalArgumentException(
                    "Input must be a positive whole number: " + number);
        }
        List<PrimeFactor> primeFactors = new ArrayList<>();
        long remaining = number;

        // Outer loop: try each candidate factor starting from 2.
        for (long candidate = SMALLEST_PRIME;
             candidate * candidate <= remaining;
             candidate++) {
            int timesUsed = countDivisions(remaining, candidate);
            if (timesUsed > 0) {
                primeFactors.add(new PrimeFactor((int) candidate, timesUsed));
                remaining = divideOut(remaining, candidate, timesUsed);
            }
        }
        // Whatever is left over (greater than 1) is itself prime.
        if (remaining > 1) {
            primeFactors.add(new PrimeFactor((int) remaining, 1));
        }
        return primeFactors;
    }

    /** Inner loop: counts how many times the factor divides evenly. */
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