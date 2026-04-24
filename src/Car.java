public class Car {

    private Engine engine;
    private int speed;
    private boolean running;

    public Car(Engine engine) {
        this.engine = engine;
        this.speed = 0;
        this.running = false;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        engine.start();
        speed = 0;
        running = true;
        System.out.println("Car started at 0 km/h.");
    }

    public void stop() {
        if (speed != 0) {
            System.out.println("Can't stop: speed is " + speed + " km/h. Brake to 0 first.");
            return;
        }
        engine.stop();
        running = false;
        System.out.println("Car stopped.");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("Car is not started.");
            return;
        }
        if (speed >= 200) {
            System.out.println("Already at max speed (200 km/h).");
            return;
        }
        int target = Math.min(speed + 20, 200);
        while (speed < target) {
            speed++;
            engine.increase();
        }
        System.out.println("Accelerated -> " + speed + " km/h");
    }

    public void brake() {
        if (!running) {
            System.out.println("Car is not started.");
            return;
        }
        if (speed == 0) {
            System.out.println("Already stopped.");
            return;
        }
        int target = Math.max(speed - 20, 0);
        while (speed > target) {
            speed--;
            engine.decrease();
        }
        System.out.println("Braked -> " + speed + " km/h");
    }

    public int getSpeed() {
        return speed;
    }
}
