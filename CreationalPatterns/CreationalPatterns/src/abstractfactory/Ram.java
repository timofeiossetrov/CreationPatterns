package abstractfactory;

import prototype.Prototype;

public interface Ram extends Component, Prototype<Ram> {

    int sizeGb();
}
