package abstractfactory;

import prototype.Prototype;

public interface Gpu extends Component, Prototype<Gpu> {

    int memoryGb();
}
