package api.network;

import java.util.ArrayList;
import java.util.List;

/** Turns the raw text of an input file into a list of integers. */
public class InputParser {

    /** Accepts numbers separated by commas, spaces, or new lines. */
    public List<Integer> parse(String rawInput) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : rawInput.trim().split("[,\\s]+")) {
            if (!token.isEmpty()) {
                numbers.add(Integer.parseInt(token));
            }
        }
        return numbers;
    }
}