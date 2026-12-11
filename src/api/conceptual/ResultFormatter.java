package api.conceptual;

import java.util.ArrayList;
import java.util.List;

public class ResultFormatter {

    private static final String FACTOR_SEPARATOR = "*";

    public String formatAll(List<List<PrimeFactor>> factorizations, String delimiter) {
        List<String> results = new ArrayList<>();
        for (List<PrimeFactor> primeFactors : factorizations) {
            results.add(formatOne(primeFactors));
        }
        return String.join(delimiter, results);
    }

    private String formatOne(List<PrimeFactor> primeFactors) {
        List<String> usedPrimes = new ArrayList<>();
        for (PrimeFactor factor : primeFactors) {
            for (int use = 0; use < factor.getTimesUsed(); use++) {
                usedPrimes.add(String.valueOf(factor.getPrime()));
            }
        }
        return usedPrimes.isEmpty() ? "1" : String.join(FACTOR_SEPARATOR, usedPrimes);
    }
}