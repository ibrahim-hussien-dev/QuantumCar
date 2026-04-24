public class CarFactory {

    public static Car createCar(String engineType) {
        Engine engine = makeEngine(engineType);
        System.out.println("Factory: Creating car with " + engineType + " engine.");
        return new Car(engine);
    }

    public static void replaceEngine(Car car, String engineType) {
        Engine engine = makeEngine(engineType);
        car.setEngine(engine);
        System.out.println("Factory: Engine replaced with " + engineType + " engine.");
    }

    private static Engine makeEngine(String type) {
        switch (type.toLowerCase()) {
            case "gas":      return new GasolineEngine();
            case "electric": return new ElectronicEngine();
            case "hybrid":   return new MixedHybridEngine();
            default:
                throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }
}
