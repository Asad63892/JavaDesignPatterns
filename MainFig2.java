public class MainFig2 {

    public static void main(String[] args) {

        // Creating a transport system with an electric engine and robot driver
        Transport cargoTransport = new Transport(new ElectricEngine(), new RobotDriver());

        cargoTransport.deliverPackage("Central Depot", "Electronic Equipment");
    }
}

/* ---------------------- INTERFACES ---------------------- */

interface Engine {
    void startMotion();
}

interface Driver {
    void controlVehicle();
}

/* ---------------------- ENGINE TYPES ---------------------- */

class CombustionEngine implements Engine {

    @Override
    public void startMotion() {
        System.out.println("Transport moving forward using a Combustion Engine...");
    }
}

class ElectricEngine implements Engine {

    @Override
    public void startMotion() {
        System.out.println("Transport moving forward using an Electric Engine...");
    }
}

/* ---------------------- DRIVER TYPES ---------------------- */

class HumanDriver implements Driver {

    @Override
    public void controlVehicle() {
        System.out.println("Human driver is controlling the transport.");
    }
}

class RobotDriver implements Driver {

    @Override
    public void controlVehicle() {
        System.out.println("Autonomous robot driver taking control of the transport.");
    }
}

/* ---------------------- TRANSPORT CLASS ---------------------- */

class Transport {

    private Engine engineType;
    private Driver driverType;

    public Transport(Engine engineType, Driver driverType) {
        this.engineType = engineType;
        this.driverType = driverType;
    }

    public void deliverPackage(String destination, String item) {
        driverType.controlVehicle();
        engineType.startMotion();
        System.out.println("Sending " + item + " to destination: " + destination);
    }
}
