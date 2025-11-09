package Assignment8;

import Assignment8.Elements.Car;
import Assignment8.Elements.Driver;
import Assignment8.Elements.Team;

public interface F1Visitor {
    void visit(Car car);
    void visit(Driver driver);
    void visit(Team team);
}
