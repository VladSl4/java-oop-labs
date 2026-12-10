package ua.opu.slabidker.lab10;

public class ModelNotFitException extends Exception {
    private final transient Model model;
    private final transient Dress dress;

    public ModelNotFitException(Model model, Dress dress) {
        super("Модель " + model.getName() + " не підходить для образу " + dress + ": " + dress.mismatch(model));
        this.model = model;
        this.dress = dress;
    }

    public Model getModel() { return model; }
    public Dress getDress() { return dress; }
}
