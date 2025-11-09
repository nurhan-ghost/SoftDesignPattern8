package Assignment8.Visitors;


import Assignment8.Elements.Car;
import Assignment8.Elements.Driver;
import Assignment8.F1Visitor;
import Assignment8.Elements.Team;

public class InspectionVisitor implements F1Visitor {

    @Override
    public void visit(Car car) {
        if (car.getHorsepower() > 1000) {
            System.out.println(" Car " + car.getModel() + " exceeds horsepower limits!");
        } else {
            System.out.println("Car " + car.getModel() + " passed inspection.");
        }
    }

    @Override
    public void visit(Driver driver) {
        if (driver.getSkill() < 0.5) {
            System.out.println(" Driver " + driver.getName() + " needs more training.");
        } else {
            System.out.println("Driver " + driver.getName() + " passed inspection.");
        }
    }

    @Override
    public void visit(Team team) {
        System.out.println("Inspecting team: " + team.getName());
    }
}

