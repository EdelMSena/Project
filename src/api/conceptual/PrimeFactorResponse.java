package api.conceptual;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactorResponse implements InputDataResponse {
    private final boolean success;
    private final List<List<PrimeFactor>> factorizations;

    public PrimeFactorResponse(List<List<PrimeFactor>> factorizations) {
        this(true, factorizations);
    }

    private PrimeFactorResponse(boolean success, List<List<PrimeFactor>> factorizations) {
        this.success = success;
        this.factorizations = new ArrayList<>(factorizations);
    }

    public static PrimeFactorResponse failure() {
        return new PrimeFactorResponse(false, new ArrayList<>());
    }

    @Override
    public boolean isSuccess() {
        return success;
    }

    @Override
    public List<List<PrimeFactor>> getFactorizations() {
        return new ArrayList<>(factorizations);
    }
}