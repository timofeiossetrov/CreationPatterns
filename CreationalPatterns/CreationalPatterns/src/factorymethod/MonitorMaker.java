package factorymethod;

public class MonitorMaker extends PeripheralMaker {

    @Override
    protected Peripheral create() {
        return new Monitor();
    }
}
