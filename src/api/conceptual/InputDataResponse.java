package api.conceptual;

import java.util.List;

public interface InputDataResponse {
    boolean isSuccess();

    List<List<PrimeFactor>> getFactorizations();
}