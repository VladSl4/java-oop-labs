package ua.opu.slabidker.lab10;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Podium implements AutoCloseable {
    private final Couturier couturier;
    private final Map<Dress, Model> program = new LinkedHashMap<>();
    private final List<Model> reserve = new ArrayList<>();

    public Podium(Couturier couturier) {
        this.couturier = couturier;
        System.out.println("Подіум відкрито для показу колекції \"" + couturier.getCollection().getName()
                + "\" від " + couturier.getName());
    }

    public void assign(Dress dress, Model model) throws ModelNotFitException {
        if (!couturier.getCollection().getDresses().contains(dress)) {
            throw new IllegalArgumentException("Образ " + dress + " не входить до колекції");
        }
        if (!dress.fits(model)) throw new ModelNotFitException(model, dress);
        program.put(dress, model);
    }

    public void addReserve(Model... models) {
        for (Model m : models) reserve.add(m);
    }

    private void check(Dress dress) throws ModelNotFitException {
        Model m = program.get(dress);
        if (!dress.fits(m)) throw new ModelNotFitException(m, dress);
    }

    private Model replace(ModelNotFitException e) throws NoReplacementException {
        Iterator<Model> it = reserve.iterator();
        while (it.hasNext()) {
            Model candidate = it.next();
            if (e.getDress().fits(candidate)) {
                it.remove();
                program.put(e.getDress(), candidate);
                return candidate;
            }
        }
        throw new NoReplacementException(e.getDress(), e);
    }

    public void prepare() {
        System.out.println("\nПеревірка моделей перед показом:");
        Iterator<Dress> it = program.keySet().iterator();
        while (it.hasNext()) {
            Dress dress = it.next();
            try {
                check(dress);
                System.out.println("  OK   " + dress + " - " + program.get(dress).getName());
            } catch (ModelNotFitException e) {
                System.out.println("  !    " + e.getMessage());
                try {
                    Model substitute = replace(e);
                    System.out.println("       -> заміна: " + substitute);
                } catch (NoReplacementException ex) {
                    System.out.println("  !!   " + ex.getMessage());
                    System.out.println("       причина: " + ex.getCause().getMessage());
                    it.remove();
                    System.out.println("       -> образ " + ex.getDress() + " виключено з програми показу");
                }
            }
        }
    }

    public void show() {
        System.out.println("\nПрограма показу:");
        int i = 1;
        for (Map.Entry<Dress, Model> e : program.entrySet()) {
            System.out.printf("  %d. %-22s %s%n", i++, e.getKey(), e.getValue());
        }
    }

    @Override
    public void close() {
        System.out.println("Подіум закрито.");
    }
}
