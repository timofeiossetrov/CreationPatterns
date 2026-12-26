package abstractfactory;

import prototype.Prototype;

public interface Cpu extends Component, Prototype<Cpu> {

    int cores();
}
