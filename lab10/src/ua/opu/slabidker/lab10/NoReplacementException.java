package ua.opu.slabidker.lab10;

public class NoReplacementException extends Exception {
    private final transient Dress dress;

    public NoReplacementException(Dress dress, ModelNotFitException cause) {
        super("Немає заміни для образу " + dress, cause);
        this.dress = dress;
    }

    public Dress getDress() { return dress; }
}
