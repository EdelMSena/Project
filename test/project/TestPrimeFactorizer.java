package project;

import api.conceptual.PrimeFactor;
import api.conceptual.PrimeFactorizer;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestPrimeFactorizer {

    private final PrimeFactorizer primeFactorizer = new PrimeFactorizer();

    @Test
    public void testOneHasNoPrimeFactors() {
        Assertions.assertTrue(primeFactorizer.findPrimeFactors(1).isEmpty());
    }

    @Test
    public void testPrimeNumberIsItsOwnFactor() {
        assertFactors(primeFactorizer.findPrimeFactors(97), 97, 1);
    }

    @Test
    public void testLeftoverPrimeAfterLoopIsIncluded() {
        // 14 = 2 * 7: the loop stops after 2, so the 7 is picked up by the leftover check
        assertFactors(primeFactorizer.findPrimeFactors(14), 2, 1, 7, 1);
    }

    @Test
    public void testPerfectSquareOfPrime() {
        assertFactors(primeFactorizer.findPrimeFactors(49), 7, 2);
    }

    @Test
    public void testRepeatedFactorsAreCounted() {
        // 360 = 2^3 * 3^2 * 5
        assertFactors(primeFactorizer.findPrimeFactors(360), 2, 3, 3, 2, 5, 1);
    }

    @Test
    public void testLargestIntegerDoesNotOverflow() {
        // Integer.MAX_VALUE is prime, so the loop runs as far as it ever will
        assertFactors(primeFactorizer.findPrimeFactors(Integer.MAX_VALUE), Integer.MAX_VALUE, 1);
    }

    @Test
    public void testZeroIsRejected() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> primeFactorizer.findPrimeFactors(0));
    }

    /** Checks the factors against alternating (prime, timesUsed) pairs, in order. */
    private void assertFactors(List<PrimeFactor> actual, int... expectedPrimesAndCounts) {
        Assertions.assertEquals(expectedPrimesAndCounts.length / 2, actual.size());
        for (int i = 0; i < actual.size(); i++) {
            Assertions.assertEquals(expectedPrimesAndCounts[2 * i], actual.get(i).getPrime());
            Assertions.assertEquals(expectedPrimesAndCounts[2 * i + 1], actual.get(i).getTimesUsed());
        }
    }
}