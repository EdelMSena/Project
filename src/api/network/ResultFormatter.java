package api.network;

import api.conceptual.PrimeFactor;
import java.util.List;

/** Turns prime factorizations into output text, one line per input number. */
public class ResultFormatter {

    private static final String LINE_SEPARATOR = "\n";

    public String formatAll(List<List<PrimeFactor>> factorizations) {
        StringBuilder text = new StringBuilder();
        for (List<PrimeFactor> primeFactors : factorizations) {
            text.append(formatOne(primeFactors)).append(LINE_SEPARATOR);
        }
        return text.toString();
    }

    /** Formats factors like "2^3*3^2*5"; the number 1 has no factors and gives "1". */
    private String formatOne(List<PrimeFactor> primeFactors) {
        if (primeFactors.isEmpty()) {
            return "1";
        }
        StringBuilder text = new StringBuilder();
        for (PrimeFactor factor : primeFactors) {
            if (text.length() > 0) {
                text.append('*');
            }
            text.append(factor.getPrime());
            if (factor.getTimesUsed() > 1) {
                text.append('^').append(factor.getTimesUsed());
            }
        }
        return text.toString();
    }
}