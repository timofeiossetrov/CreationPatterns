package factorymethod;

public class MouseMaker extends PeripheralMaker {

    @Override
    protected Peripheral create() {
        return new Mouse();
    }
}
