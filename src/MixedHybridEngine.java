// Hybrid delegates to Electric below 50, Gas at 50 and above.
// Only one sub-engine runs at a time to save cost.
public class MixedHybridEngine implements Engine {

    private GasolineEngine gasEngine;
    private ElectronicEngine electricEngine;
    private int speed;

    public MixedHybridEngine() {
        gasEngine = new GasolineEngine();
        electricEngine = new ElectronicEngine();
        speed = 0;
    }

    @Override
    public void start() {
        speed = 0;
        electricEngine.start(); // speed is 0, so electric kicks in first
        System.out.println("[Hybrid] Engine started in electric mode.");
    }

    @Override
    public void stop() {
        if (speed < 50) {
            electricEngine.stop();
        } else {
            gasEngine.stop();
        }
        System.out.println("[Hybrid] Engine stopped.");
    }

    @Override
    public void increase() {
        speed++;
        if (speed < 50) {
            electricEngine.increase();
        } else {
            gasEngine.increase();
        }
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
        if (speed < 50) {
            electricEngine.decrease();
        } else {
            gasEngine.decrease();
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
