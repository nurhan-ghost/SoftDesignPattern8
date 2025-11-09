package Assignment8.Visitors;


import Assignment8.Elements.Car;
import Assignment8.Elements.Driver;
import Assignment8.F1Visitor;
import Assignment8.Elements.Team;

public class PerformanceVisitor implements F1Visitor {

    @Override
    public void visit(Car car) {
        double performanceScore = car.getHorsepower() * car.getAerodynamics();
        System.out.printf("Car %s performance score: %.2f%n",
                car.getModel(), performanceScore);
    }

    @Override
    public void visit(Driver driver) {
        double performanceScore = driver.getSkill() * (1 + driver.getExperience() / 10.0);
        System.out.printf("Driver %s performance score: %.2f%n",
                driver.getName(), performanceScore);
    }

    @Override
    public void visit(Team team) {
        System.out.println("Analyzing team performance: " + team.getName());
    }
}

