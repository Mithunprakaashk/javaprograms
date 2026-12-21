
abstract class RobotModule {
    private final String moduleId;

    RobotModule(String moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module ID: " + moduleId);
        System.out.println("Module initialized successfully.");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(String id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Navigation module is controlling robot movement.");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(String id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Object Detection module is detecting objects.");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(String id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle Avoidance module is detecting and avoiding obstacles.");
    }
}

public class AutonomousRobotControlSystem {
    public static void main(String[] args) {

        RobotModule r1 = new Navigation("NAV101");
        RobotModule r2 = new ObjectDetection("OBJ102");
        RobotModule r3 = new ObstacleAvoidance("OBS103");

        System.out.println("===== NAVIGATION MODULE =====");
        r1.initialize();
        r1.executeOperation();

        System.out.println("\n===== OBJECT DETECTION MODULE =====");
        r2.initialize();
        r2.executeOperation();

        System.out.println("\n===== OBSTACLE AVOIDANCE MODULE =====");
        r3.initialize();
        r3.executeOperation();
    }
}
