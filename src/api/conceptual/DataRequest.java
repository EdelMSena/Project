package api.conceptual;

import java.util.List;

public interface DataRequest {

    /** The positive whole numbers to factor. */
    List<Integer> getNumbers();
}