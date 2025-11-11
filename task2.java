// Engine.java
interface Engine {
    void move();
}

// Driver.java
interface Driver {
    void navigate();
}

// CombustionEngine.java
class CombustionEngine implements Engine {
    public void move() {
        System.out.println("Moving using Combustion Engine...");
    }
}

// ElectricEngine.java
class ElectricEngine implements Engine {
    public void move() {
        System.out.println("Moving using Electric Engine...");
    }
}

// Human.java
class Human implements Driver {
    public void navigate() {
        System.out.println("Human is navigating the vehicle.");
    }
}

// Robot.java
class Robot implements Driver {
    public void navigate() {
        System.out.println("Robot is navigating the vehicle.");
    }
}

// Transport.java
class Transport {
    private Engine engine;
    private Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        driver.navigate();
        engine.move();
        System.out.println("Delivering " + cargo + " to " + destination);
    }
}

// MainFig2.java
public class task2 {
    public static void main(String[] args) {
        Transport transport = new Transport(new ElectricEngine(), new Robot());
        transport.deliver("Warehouse A", "Medical Supplies");
    }
}
