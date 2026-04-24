public class GasolineEngine implements Engine {

    private int speed;

    public GasolineEngine() {
        this.speed = 0;
    }

    @Override
    public void start() {
        speed = 0;
        System.out.println("[Gasoline] Engine started.");
    }

    @Override
    public void stop() {
        System.out.println("[Gasoline] Engine stopped.");
    }

    @Override
    public void increase() {
        speed++;
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
