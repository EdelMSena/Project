package api.conceptual;

import api.process.DataStorageKey;
import java.util.ArrayList;
import java.util.List;

public class ConceptualImp implements ComputeInputData {
    private final DataStorageKey dataStorageKey;
    private final PrimeFactorizer primeFactorizer = new PrimeFactorizer();

    public ConceptualImp(DataStorageKey dataStorageKey) {
        this.dataStorageKey = dataStorageKey;
    }

    @Override
    public InputDataResponse getSourceDetails(
            DataRequest dataRequest,
            FactorsLoading factors) {
        List<List<PrimeFactor>> factorizations = new ArrayList<>();
        for (int number : dataRequest.getNumbers()) {
            factorizations.add(primeFactorizer.findPrimeFactors(number));
        }
        return new PrimeFactorResponse(factorizations);
    }
}