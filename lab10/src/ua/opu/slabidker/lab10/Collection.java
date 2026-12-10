package ua.opu.slabidker.lab10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Collection {
    private final String name;
    private final List<Dress> dresses = new ArrayList<>();

    public Collection(String name, Dress... dresses) {
        this.name = name;
        Collections.addAll(this.dresses, dresses);
    }

    public String getName() { return name; }

    public List<Dress> getDresses() {
        return Collections.unmodifiableList(dresses);
    }
}
