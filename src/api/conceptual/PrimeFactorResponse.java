package api.conceptual;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactorResponse implements InputDataResponse {
    private final List<List<PrimeFactor>> factorizations;

    public PrimeFactorResponse(List<List<PrimeFactor>> factorizations) {
        this.factorizations = new ArrayList<>(factorizations);
    }

    @Override
    public List<List<PrimeFactor>> getFactorizations() {
        return new ArrayList<>(factorizations);
    }
}