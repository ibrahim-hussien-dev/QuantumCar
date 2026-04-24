public class ElectronicEngine implements Engine {

    private int speed;

    public ElectronicEngine() {
        this.speed = 0;
    }

    @Override
    public void start() {
        speed = 0;
        System.out.println("[Electric] Engine started.");
    }

    @Override
    public void stop() {
        System.out.println("[Electric] Engine stopped.");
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
