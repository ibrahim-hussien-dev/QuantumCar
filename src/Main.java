public class Main {

    public static void main(String[] args) {

        System.out.println("========== Gas Car ==========");
        Car gasCar = CarFactory.createCar("gas");
        gasCar.start();
        gasCar.accelerate();   // 20
        gasCar.accelerate();   // 40
        gasCar.brake();        // 20
        gasCar.stop();         // can't, still at 20
        gasCar.brake();        // 0
        gasCar.stop();

        System.out.println("\n========== Electric Car ==========");
        Car electricCar = CarFactory.createCar("electric");
        electricCar.start();
        electricCar.accelerate();  // 20
        electricCar.accelerate();  // 40
        electricCar.brake();       // 20
        electricCar.brake();       // 0
        electricCar.stop();

        System.out.println("\n========== Hybrid Car ==========");
        Car hybridCar = CarFactory.createCar("hybrid");
        hybridCar.start();
        hybridCar.accelerate();  // 20  -> electric
        hybridCar.accelerate();  // 40  -> electric
        hybridCar.accelerate();  // 60  -> gas kicks in after 50
        hybridCar.accelerate();  // 80  -> gas
        hybridCar.brake();       // 60  -> gas
        hybridCar.brake();       // 40  -> electric takes over
        hybridCar.brake();       // 20
        hybridCar.brake();       // 0
        hybridCar.stop();

        System.out.println("\n========== Replace Engine ==========");
        CarFactory.replaceEngine(gasCar, "hybrid");
        gasCar.start();
        gasCar.accelerate();  // 20 -> electric
        gasCar.accelerate();  // 40 -> electric
        gasCar.accelerate();  // 60 -> gas
        gasCar.brake();       // 40
        gasCar.brake();       // 20
        gasCar.brake();       // 0
        gasCar.stop();
    }
}
