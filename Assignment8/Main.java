package Assignment8;
import Assignment8.Elements.Car;
import Assignment8.Elements.Driver;
import Assignment8.Elements.Team;
import Assignment8.Visitors.InspectionVisitor;
import Assignment8.Visitors.PerformanceVisitor;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        F1Element team = new Team("Mercedes AMG",
                Arrays.asList(
                        new Driver("Lewis Hamilton", 17, 0.95),
                        new Car("W15", 980, 0.92)
                ));

        F1Visitor performanceVisitor = new PerformanceVisitor();
        F1Visitor inspectionVisitor = new InspectionVisitor();

        System.out.println("--- PERFORMANCE ANALYSIS ---");
        team.accept(performanceVisitor);

        System.out.println("\n--- TECHNICAL INSPECTION ---");
        team.accept(inspectionVisitor);
    }
}

