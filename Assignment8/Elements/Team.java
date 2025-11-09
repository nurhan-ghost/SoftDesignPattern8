package Assignment8.Elements;


import Assignment8.F1Element;
import Assignment8.F1Visitor;

import java.util.List;

public class Team implements F1Element {
    private final String name;
    private final List<F1Element> members;

    public Team(String name, List<F1Element> members) {
        this.name = name;
        this.members = members;
    }

    public String getName() {
        return name;
    }

    public List<F1Element> getMembers() {
        return members;
    }

    @Override
    public void accept(F1Visitor visitor) {
        visitor.visit(this);
        for (F1Element member : members) {
            member.accept(visitor);
        }
    }
}

