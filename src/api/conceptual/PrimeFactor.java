package api.conceptual;

public class PrimeFactor {
    private final int prime;
    private final int timesUsed;

    public PrimeFactor(int prime, int timesUsed) {
        this.prime = prime;
        this.timesUsed = timesUsed;
    }

    public int getPrime() {
        return prime;
    }

    public int getTimesUsed() {
        return timesUsed;
    }
}