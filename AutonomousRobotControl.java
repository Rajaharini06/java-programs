
abstract class RobotModule {

    private final int moduleId;

    // Constructor
    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    // Common module identification
    void displayModuleId() {
        System.out.println("Module ID: " + moduleId);
    }

    // Common initialization procedure
    void initialize() {
        System.out.println("Module Initialized Successfully");
    }

    // Specific operation
    abstract void executeOperation();
}

// Navigation Module
class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Navigation Module:");
        System.out.println("Robot is moving towards the destination");
    }
}

// Object Detection Module
class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Object Detection Module:");
        System.out.println("Robot is detecting nearby objects");
    }
}

// Obstacle Avoidance Module
class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle Avoidance Module:");
        System.out.println("Robot is detecting and avoiding obstacles");
    }
}

// Main Class
public class AutonomousRobotControl {

    public static void main(String[] args) {

        RobotModule r1 = new Navigation(101);
        RobotModule r2 = new ObjectDetection(102);
        RobotModule r3 = new ObstacleAvoidance(103);

        System.out.println("=== NAVIGATION ===");
        r1.displayModuleId();
        r1.initialize();
        r1.executeOperation();

        System.out.println("\n=== OBJECT DETECTION ===");
        r2.displayModuleId();
        r2.initialize();
        r2.executeOperation();

        System.out.println("\n=== OBSTACLE AVOIDANCE ===");
        r3.displayModuleId();
        r3.initialize();
        r3.executeOperation();
    }
}
