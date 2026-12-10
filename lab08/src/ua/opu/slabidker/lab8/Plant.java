package ua.opu.slabidker.lab8;

public abstract class Plant {
    protected String name;

    protected Plant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract String careTips();
}
