package api.conceptual;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private static final String NUMBERS_ONLY = "[\\d,\\s]+";
    private static final String SEPARATORS = "[,\\s]+";

    public boolean containsOnlyNumbers(String text) {
        return text.matches(NUMBERS_ONLY);
    }

    public List<Integer> parse(String text) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : text.trim().split(SEPARATORS)) {
            if (!token.isEmpty()) {
                numbers.add(Integer.parseInt(token));
            }
        }
        return numbers;
    }
}