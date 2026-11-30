package api.network;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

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