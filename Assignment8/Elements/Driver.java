package Assignment8.Elements;


import Assignment8.F1Element;
import Assignment8.F1Visitor;

public class Driver implements F1Element {
    private final String name;
    private final int experience;
    private final double skill;

    public Driver(String name, int experience, double skill) {
        this.name = name;
        this.experience = experience;
        this.skill = skill;
    }

    public String getName() {
        return name;
    }

    public int getExperience() {
        return experience;
    }

    public double getSkill() {
        return skill;
    }

    @Override
    public void accept(F1Visitor visitor) {
        visitor.visit(this);
    }
}

