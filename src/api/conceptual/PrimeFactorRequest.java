package api.conceptual;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactorRequest implements DataRequest {
    private final List<Integer> numbers;

    public PrimeFactorRequest(List<Integer> numbers) {
        this.numbers = new ArrayList<>(numbers);
    }

    @Override
    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }
}