package Assignment8.Elements;


import Assignment8.F1Element;
import Assignment8.F1Visitor;

public class Car implements F1Element {
    private final String model;
    private final int horsepower;
    private final double aerodynamics;

    public Car(String model, int horsepower, double aerodynamics) {
        this.model = model;
        this.horsepower = horsepower;
        this.aerodynamics = aerodynamics;
    }

    public String getModel() {
        return model;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public double getAerodynamics() {
        return aerodynamics;
    }

    @Override
    public void accept(F1Visitor visitor) {
        visitor.visit(this);
    }
}

