package factorymethod;

import prototype.Prototype;

public interface Peripheral extends Prototype<Peripheral> {

    String name();

    int price();
}
